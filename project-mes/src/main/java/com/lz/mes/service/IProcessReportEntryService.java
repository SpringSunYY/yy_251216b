package com.lz.mes.service;

import java.util.List;
import com.lz.mes.model.domain.ProcessReportEntry;
import com.lz.mes.model.vo.processReportEntry.ProcessReportEntryVo;
import com.lz.mes.model.dto.processReportEntry.ProcessReportEntryQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 工序报工数据录入Service接口
 * 
 * @author YY
 * @date 2026-05-11
 */
public interface IProcessReportEntryService extends IService<ProcessReportEntry>
{
    //region mybatis代码
    /**
     * 查询工序报工数据录入
     * 
     * @param id 工序报工数据录入主键
     * @return 工序报工数据录入
     */
    public ProcessReportEntry selectProcessReportEntryById(Long id);

    /**
     * 查询工序报工数据录入列表
     * 
     * @param processReportEntry 工序报工数据录入
     * @return 工序报工数据录入集合
     */
    public List<ProcessReportEntry> selectProcessReportEntryList(ProcessReportEntry processReportEntry);

    /**
     * 新增工序报工数据录入
     * 
     * @param processReportEntry 工序报工数据录入
     * @return 结果
     */
    public int insertProcessReportEntry(ProcessReportEntry processReportEntry);

    /**
     * 修改工序报工数据录入
     * 
     * @param processReportEntry 工序报工数据录入
     * @return 结果
     */
    public int updateProcessReportEntry(ProcessReportEntry processReportEntry);

    /**
     * 批量删除工序报工数据录入
     * 
     * @param ids 需要删除的工序报工数据录入主键集合
     * @return 结果
     */
    public int deleteProcessReportEntryByIds(Long[] ids);

    /**
     * 删除工序报工数据录入信息
     * 
     * @param id 工序报工数据录入主键
     * @return 结果
     */
    public int deleteProcessReportEntryById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param processReportEntryQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<ProcessReportEntry> getQueryWrapper(ProcessReportEntryQuery processReportEntryQuery);

    /**
     * 转换vo
     *
     * @param processReportEntryList ProcessReportEntry集合
     * @return ProcessReportEntryVO集合
     */
    List<ProcessReportEntryVo> convertVoList(List<ProcessReportEntry> processReportEntryList);

    /**
     * 导入工序报工数据录入数据
     *
     * @param processReportEntryList 工序报工数据录入数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importProcessReportEntryData(List<ProcessReportEntry> processReportEntryList, Boolean isUpdateSupport, String operName);
}
