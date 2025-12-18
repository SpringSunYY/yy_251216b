package com.lz.manage.mapper;

import java.util.List;
import com.lz.manage.model.domain.SignUpInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 报名Mapper接口
 * 
 * @author YY
 * @date 2025-12-18
 */
public interface SignUpInfoMapper extends BaseMapper<SignUpInfo>
{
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
     * 删除报名
     * 
     * @param id 报名主键
     * @return 结果
     */
    public int deleteSignUpInfoById(Long id);

    /**
     * 批量删除报名
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSignUpInfoByIds(Long[] ids);
}
