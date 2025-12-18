package com.lz.manage.service;

import java.util.List;
import com.lz.manage.model.domain.ProjectInfo;
import com.lz.manage.model.vo.projectInfo.ProjectInfoVo;
import com.lz.manage.model.dto.projectInfo.ProjectInfoQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 项目信息Service接口
 *
 * @author YY
 * @date 2025-12-18
 */
public interface IProjectInfoService extends IService<ProjectInfo>
{
    //region mybatis代码
    /**
     * 查询项目信息
     *
     * @param id 项目信息主键
     * @return 项目信息
     */
    public ProjectInfo selectProjectInfoById(Long id);

    /**
     * 查询项目信息列表
     *
     * @param projectInfo 项目信息
     * @return 项目信息集合
     */
    public List<ProjectInfo> selectProjectInfoList(ProjectInfo projectInfo);

    /**
     * 新增项目信息
     *
     * @param projectInfo 项目信息
     * @return 结果
     */
    public int insertProjectInfo(ProjectInfo projectInfo);

    /**
     * 修改项目信息
     *
     * @param projectInfo 项目信息
     * @return 结果
     */
    public int updateProjectInfo(ProjectInfo projectInfo);

    /**
     * 批量删除项目信息
     *
     * @param ids 需要删除的项目信息主键集合
     * @return 结果
     */
    public int deleteProjectInfoByIds(Long[] ids);

    /**
     * 删除项目信息信息
     *
     * @param id 项目信息主键
     * @return 结果
     */
    public int deleteProjectInfoById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param projectInfoQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<ProjectInfo> getQueryWrapper(ProjectInfoQuery projectInfoQuery);

    /**
     * 转换vo
     *
     * @param projectInfoList ProjectInfo集合
     * @return ProjectInfoVO集合
     */
    List<ProjectInfoVo> convertVoList(List<ProjectInfo> projectInfoList);

    /**
     * 导入项目信息数据
     *
     * @param projectInfoList 项目信息数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importProjectInfoData(List<ProjectInfo> projectInfoList, Boolean isUpdateSupport, String operName);

    /**
     * 自动更新项目状态
     */
    void autoUpdateProjectStatus();
}
