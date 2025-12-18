package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.annotation.DataScope;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import com.lz.manage.mapper.SignUpInfoMapper;
import com.lz.manage.model.domain.ProjectInfo;
import com.lz.manage.model.domain.SignUpInfo;
import com.lz.manage.model.dto.signUpInfo.SignUpInfoQuery;
import com.lz.manage.model.enums.ProjectStatusEnum;
import com.lz.manage.model.enums.SignUpStatusEnum;
import com.lz.manage.model.vo.signUpInfo.SignUpInfoVo;
import com.lz.manage.service.IProjectInfoService;
import com.lz.manage.service.ISignUpInfoService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 报名Service业务层处理
 *
 * @author YY
 * @date 2025-12-18
 */
@Service
public class SignUpInfoServiceImpl extends ServiceImpl<SignUpInfoMapper, SignUpInfo> implements ISignUpInfoService {
    private static final Logger log = LoggerFactory.getLogger(SignUpInfoServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private SignUpInfoMapper signUpInfoMapper;

    @Resource
    private IProjectInfoService projectInfoService;

    @Resource
    private ISysUserService sysUserService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询报名
     *
     * @param id 报名主键
     * @return 报名
     */
    @Override
    public SignUpInfo selectSignUpInfoById(Long id) {
        return signUpInfoMapper.selectSignUpInfoById(id);
    }

    /**
     * 查询报名列表
     *
     * @param signUpInfo 报名
     * @return 报名
     */
    @DataScope(deptAlias = "tb_sign_up_info", userAlias = "tb_sign_up_info")
    @Override
    public List<SignUpInfo> selectSignUpInfoList(SignUpInfo signUpInfo) {
        List<SignUpInfo> signUpInfos = signUpInfoMapper.selectSignUpInfoList(signUpInfo);
        for (SignUpInfo info : signUpInfos) {
            ProjectInfo projectInfo = projectInfoService.selectProjectInfoById(info.getProjectId());
            if (StringUtils.isNotNull(projectInfo)) {
                info.setProjectName(projectInfo.getProjectName());
            }
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
            SysUser auditUser = sysUserService.selectUserById(info.getAuditUserId());
            if (StringUtils.isNotNull(auditUser)) {
                info.setAuditUserName(auditUser.getUserName());
            }
        }
        return signUpInfos;
    }

    /**
     * 新增报名
     *
     * @param signUpInfo 报名
     * @return 结果
     */
    @Override
    public int insertSignUpInfo(SignUpInfo signUpInfo) {
        vailProject(signUpInfo);
        signUpInfo.setUserId(SecurityUtils.getUserId());
        //查询用户是否已经报名此项目
        List<SignUpInfo> list = this.list(new LambdaQueryWrapper<SignUpInfo>()
                .eq(SignUpInfo::getUserId, signUpInfo.getUserId())
                .eq(SignUpInfo::getProjectId, signUpInfo.getProjectId()));
        if (StringUtils.isNotEmpty(list)) {
            throw new ServiceException("用户已经报名此项目");
        }
        signUpInfo.setSignUpStatus(SignUpStatusEnum.SIGN_UP_STATUS_0.getValue());
        signUpInfo.setCreateTime(DateUtils.getNowDate());
        return signUpInfoMapper.insertSignUpInfo(signUpInfo);
    }

    private ProjectInfo vailProject(SignUpInfo signUpInfo) {
        ProjectInfo projectInfo = projectInfoService.selectProjectInfoById(signUpInfo.getProjectId());
        if (StringUtils.isNull(projectInfo)) {
            throw new ServiceException("项目不存在");
        }
        if (!projectInfo.getProjectStatus().equals(ProjectStatusEnum.PROJECT_STATUS_1.getValue())) {
            throw new ServiceException("项目未开始或已结束");
        }
        //如果当前时间在结束时间之后
        if (DateUtils.addDays(projectInfo.getEndTime(), 1).before(DateUtils.getNowDate())) {
            projectInfo.setProjectStatus(ProjectStatusEnum.PROJECT_STATUS_2.getValue());
        }
        if (projectInfo.getQuotaLimit() <= projectInfo.getCurrentNumber()) {
            throw new ServiceException("项目已满，不可报名");
        }
        return projectInfo;
    }

    /**
     * 修改报名
     *
     * @param signUpInfo 报名
     * @return 结果
     */
    @Override
    public int updateSignUpInfo(SignUpInfo signUpInfo) {
        signUpInfo.setUpdateTime(DateUtils.getNowDate());
        return signUpInfoMapper.updateSignUpInfo(signUpInfo);
    }

    @Override
    public int auditSignUpInfo(SignUpInfo signUpInfo) {
        //首先查询是否已经审核成功
        SignUpInfo auditSignUpInfo = this.selectSignUpInfoById(signUpInfo.getId());
        if (SignUpStatusEnum.SIGN_UP_STATUS_1.getValue().equals(auditSignUpInfo.getSignUpStatus())) {
            throw new ServiceException("用户已经审核成功");
        }
        //查询该报名
        ProjectInfo projectInfo = vailProject(auditSignUpInfo);
        if (signUpInfo.getSignUpStatus().equals(SignUpStatusEnum.SIGN_UP_STATUS_1.getValue())) {
            projectInfo.setCurrentNumber(projectInfo.getCurrentNumber() + 1L);
            projectInfoService.updateById(projectInfo);
        }
        signUpInfo.setAuditUserId(SecurityUtils.getUserId());
        signUpInfo.setAuditTime(DateUtils.getNowDate());
        return signUpInfoMapper.updateSignUpInfo(signUpInfo);
    }

    /**
     * 批量删除报名
     *
     * @param ids 需要删除的报名主键
     * @return 结果
     */
    @Override
    public int deleteSignUpInfoByIds(Long[] ids) {
        return signUpInfoMapper.deleteSignUpInfoByIds(ids);
    }

    /**
     * 删除报名信息
     *
     * @param id 报名主键
     * @return 结果
     */
    @Override
    public int deleteSignUpInfoById(Long id) {
        return signUpInfoMapper.deleteSignUpInfoById(id);
    }

    //endregion
    @Override
    public QueryWrapper<SignUpInfo> getQueryWrapper(SignUpInfoQuery signUpInfoQuery) {
        QueryWrapper<SignUpInfo> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = signUpInfoQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = signUpInfoQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        Long projectId = signUpInfoQuery.getProjectId();
        queryWrapper.eq(StringUtils.isNotNull(projectId), "project_id", projectId);

        Long userId = signUpInfoQuery.getUserId();
        queryWrapper.eq(StringUtils.isNotNull(userId), "user_id", userId);

        String signUpStatus = signUpInfoQuery.getSignUpStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(signUpStatus), "sign_up_status", signUpStatus);

        Date createTime = signUpInfoQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<SignUpInfoVo> convertVoList(List<SignUpInfo> signUpInfoList) {
        if (StringUtils.isEmpty(signUpInfoList)) {
            return Collections.emptyList();
        }
        return signUpInfoList.stream().map(SignUpInfoVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入报名数据
     *
     * @param signUpInfoList  报名数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importSignUpInfoData(List<SignUpInfo> signUpInfoList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(signUpInfoList) || signUpInfoList.size() == 0) {
            throw new ServiceException("导入报名数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (SignUpInfo signUpInfo : signUpInfoList) {
            try {
                // 验证是否存在这个报名
                Long id = signUpInfo.getId();
                SignUpInfo signUpInfoExist = null;
                if (StringUtils.isNotNull(id)) {
                    signUpInfoExist = signUpInfoMapper.selectSignUpInfoById(id);
                }
                if (StringUtils.isNull(signUpInfoExist)) {
                    BeanValidators.validateWithException(validator, signUpInfo);
                    signUpInfo.setCreateTime(DateUtils.getNowDate());
                    signUpInfoMapper.insertSignUpInfo(signUpInfo);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、报名 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, signUpInfo);
                    signUpInfo.setUpdateTime(DateUtils.getNowDate());
                    signUpInfoMapper.updateSignUpInfo(signUpInfo);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、报名 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、报名 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = signUpInfo.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、报名 " + idStr + " 导入失败：";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

}
