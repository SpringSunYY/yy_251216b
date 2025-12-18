package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import com.lz.manage.mapper.ProjectInfoMapper;
import com.lz.manage.model.domain.ProjectInfo;
import com.lz.manage.model.dto.projectInfo.ProjectInfoQuery;
import com.lz.manage.model.enums.ProjectStatusEnum;
import com.lz.manage.model.vo.projectInfo.ProjectInfoVo;
import com.lz.manage.service.IProjectInfoService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 项目信息Service业务层处理
 *
 * @author YY
 * @date 2025-12-18
 */
@Service
public class ProjectInfoServiceImpl extends ServiceImpl<ProjectInfoMapper, ProjectInfo> implements IProjectInfoService {
    private static final Logger log = LoggerFactory.getLogger(ProjectInfoServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;


    @Resource
    private ISysUserService sysUserService;

    @Resource
    private ProjectInfoMapper projectInfoMapper;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询项目信息
     *
     * @param id 项目信息主键
     * @return 项目信息
     */
    @Override
    public ProjectInfo selectProjectInfoById(Long id) {
        return projectInfoMapper.selectProjectInfoById(id);
    }

    /**
     * 查询项目信息列表
     *
     * @param projectInfo 项目信息
     * @return 项目信息
     */
    @Override
    public List<ProjectInfo> selectProjectInfoList(ProjectInfo projectInfo) {
        List<ProjectInfo> projectInfos = projectInfoMapper.selectProjectInfoList(projectInfo);
        for (ProjectInfo info : projectInfos) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return projectInfos;
    }

    /**
     * 新增项目信息
     *
     * @param projectInfo 项目信息
     * @return 结果
     */
    @Override
    public int insertProjectInfo(ProjectInfo projectInfo) {
        initData(projectInfo);
        projectInfo.setCurrentNumber(0L);
        projectInfo.setUserId(SecurityUtils.getUserId());
        projectInfo.setCreateTime(DateUtils.getNowDate());
        return projectInfoMapper.insertProjectInfo(projectInfo);
    }

    private void initData(ProjectInfo projectInfo) {
        //如果开始时间在结束时间之后
        if (projectInfo.getStartTime().after(projectInfo.getEndTime())) {
            throw new ServiceException("开始时间不能在结束时间之后");
        }
        //如果开始时间是今天，这项目状态为进行中
        String nowData = DateUtils.getDate();
        String startDateStr = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, projectInfo.getStartTime());
        if (startDateStr.equals(nowData)) {
            projectInfo.setProjectStatus(ProjectStatusEnum.PROJECT_STATUS_1.getValue());
        } else {
            projectInfo.setProjectStatus(ProjectStatusEnum.PROJECT_STATUS_0.getValue());
        }
        //如果当前时间在结束时间之后
        if (DateUtils.addDays(projectInfo.getEndTime(), 1).before(DateUtils.getNowDate())) {
            projectInfo.setProjectStatus(ProjectStatusEnum.PROJECT_STATUS_2.getValue());
        }
    }

    /**
     * 修改项目信息
     *
     * @param projectInfo 项目信息
     * @return 结果
     */
    @Override
    public int updateProjectInfo(ProjectInfo projectInfo) {
        initData(projectInfo);
        projectInfo.setUpdateTime(DateUtils.getNowDate());
        return projectInfoMapper.updateProjectInfo(projectInfo);
    }

    /**
     * 批量删除项目信息
     *
     * @param ids 需要删除的项目信息主键
     * @return 结果
     */
    @Override
    public int deleteProjectInfoByIds(Long[] ids) {
        return projectInfoMapper.deleteProjectInfoByIds(ids);
    }

    /**
     * 删除项目信息信息
     *
     * @param id 项目信息主键
     * @return 结果
     */
    @Override
    public int deleteProjectInfoById(Long id) {
        return projectInfoMapper.deleteProjectInfoById(id);
    }

    //endregion
    @Override
    public QueryWrapper<ProjectInfo> getQueryWrapper(ProjectInfoQuery projectInfoQuery) {
        QueryWrapper<ProjectInfo> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = projectInfoQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = projectInfoQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String projectName = projectInfoQuery.getProjectName();
        queryWrapper.like(StringUtils.isNotEmpty(projectName), "project_name", projectName);

        String projectStatus = projectInfoQuery.getProjectStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(projectStatus), "project_status", projectStatus);

        Date createTime = projectInfoQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<ProjectInfoVo> convertVoList(List<ProjectInfo> projectInfoList) {
        if (StringUtils.isEmpty(projectInfoList)) {
            return Collections.emptyList();
        }
        return projectInfoList.stream().map(ProjectInfoVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入项目信息数据
     *
     * @param projectInfoList 项目信息数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importProjectInfoData(List<ProjectInfo> projectInfoList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(projectInfoList) || projectInfoList.size() == 0) {
            throw new ServiceException("导入项目信息数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (ProjectInfo projectInfo : projectInfoList) {
            try {
                // 验证是否存在这个项目信息
                Long id = projectInfo.getId();
                ProjectInfo projectInfoExist = null;
                if (StringUtils.isNotNull(id)) {
                    projectInfoExist = projectInfoMapper.selectProjectInfoById(id);
                }
                if (StringUtils.isNull(projectInfoExist)) {
                    BeanValidators.validateWithException(validator, projectInfo);
                    projectInfo.setCreateTime(DateUtils.getNowDate());
                    projectInfoMapper.insertProjectInfo(projectInfo);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>" + successNum + "、项目信息 " + idStr + " 导入成功");
                } else if (isUpdateSupport) {
                    BeanValidators.validateWithException(validator, projectInfo);
                    projectInfo.setUpdateTime(DateUtils.getNowDate());
                    projectInfoMapper.updateProjectInfo(projectInfo);
                    successNum++;
                    successMsg.append("<br/>" + successNum + "、项目信息 " + id.toString() + " 更新成功");
                } else {
                    failureNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                    failureMsg.append("<br/>" + failureNum + "、项目信息 " + idStr + " 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = projectInfo.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、项目信息 " + idStr + " 导入失败：";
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

    @Override
    public void autoUpdateProjectStatus() {
        //查询到所有未结束的项目
        List<ProjectInfo> projectInfos = this.list(new LambdaQueryWrapper<ProjectInfo>()
                .ne(ProjectInfo::getProjectStatus, ProjectStatusEnum.PROJECT_STATUS_2.getValue()));
        for (ProjectInfo projectInfo : projectInfos) {
            try {
                initData(projectInfo);
            } catch (Exception e) {
                log.error("项目信息自动更新项目状态异常：{},{}", projectInfo.getId(),projectInfo.getProjectName());
            }
        }
        this.updateBatchById(projectInfos);
    }

}
