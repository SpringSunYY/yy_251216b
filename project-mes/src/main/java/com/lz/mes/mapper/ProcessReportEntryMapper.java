package com.lz.mes.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lz.mes.model.domain.ProcessReportEntry;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lz.mes.model.domain.ProcessScanReport;

/**
 * 工序报工数据录入Mapper接口
 * 
 * @author YY
 * @date 2026-05-11
 */
public interface ProcessReportEntryMapper extends BaseMapper<ProcessReportEntry>
{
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
     * 删除工序报工数据录入
     * 
     * @param id 工序报工数据录入主键
     * @return 结果
     */
    public int deleteProcessReportEntryById(Long id);

    /**
     * 批量删除工序报工数据录入
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProcessReportEntryByIds(Long[] ids);

    default List<ProcessReportEntry> selectProcessReportEntryListByReportNo(ProcessScanReport processScanReportByReportNo){
        return selectList(new QueryWrapper<ProcessReportEntry>().eq("report_no", processScanReportByReportNo.getReportNo()));
    };
}
