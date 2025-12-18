package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.SignUpInfo;
import com.lz.manage.model.vo.signUpInfo.SignUpInfoVo;
import com.lz.manage.model.dto.signUpInfo.SignUpInfoQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 报名Service接口
 *
 * @author YY
 * @date 2025-12-18
 */
public interface ISignUpInfoService extends IService<SignUpInfo>
{
    //region mybatis代码
    /**
     * 查询报名
     *
     * @param id 报名主键
     * @return 报名
     */
    public SignUpInfo selectSignUpInfoById(Long id);

    /**
     * 查询报名列表
     *
     * @param signUpInfo 报名
     * @return 报名集合
     */
    public List<SignUpInfo> selectSignUpInfoList(SignUpInfo signUpInfo);

    /**
     * 新增报名
     *
     * @param signUpInfo 报名
     * @return 结果
     */
    public int insertSignUpInfo(SignUpInfo signUpInfo);

    /**
     * 修改报名
     *
     * @param signUpInfo 报名
     * @return 结果
     */
    public int updateSignUpInfo(SignUpInfo signUpInfo);


    /**
     * 生和报名
     * @param signUpInfo 报名
     * @return
     */
    int auditSignUpInfo(SignUpInfo signUpInfo);
    /**
     * 批量删除报名
     *
     * @param ids 需要删除的报名主键集合
     * @return 结果
     */
    public int deleteSignUpInfoByIds(Long[] ids);

    /**
     * 删除报名信息
     *
     * @param id 报名主键
     * @return 结果
     */
    public int deleteSignUpInfoById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param signUpInfoQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<SignUpInfo> getQueryWrapper(SignUpInfoQuery signUpInfoQuery);

    /**
     * 转换vo
     *
     * @param signUpInfoList SignUpInfo集合
     * @return SignUpInfoVO集合
     */
    List<SignUpInfoVo> convertVoList(List<SignUpInfo> signUpInfoList);

    /**
     * 导入报名数据
     *
     * @param signUpInfoList 报名数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importSignUpInfoData(List<SignUpInfo> signUpInfoList, Boolean isUpdateSupport, String operName);
}
