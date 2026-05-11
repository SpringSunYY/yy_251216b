package com.lz.mes.mapper;

import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lz.mes.model.domain.ProcessScanReport;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 工序扫码报工Mapper接口
 * 
 * @author YY
 * @date 2026-05-11
 */
public interface ProcessScanReportMapper extends BaseMapper<ProcessScanReport>
{
    /**
     * 查询工序扫码报工
     * 
     * @param id 工序扫码报工主键
     * @return 工序扫码报工
     */
    public ProcessScanReport selectProcessScanReportById(Long id);

    /**
     * 查询工序扫码报工列表
     * 
     * @param processScanReport 工序扫码报工
     * @return 工序扫码报工集合
     */
    public List<ProcessScanReport> selectProcessScanReportList(ProcessScanReport processScanReport);

    /**
     * 新增工序扫码报工
     * 
     * @param processScanReport 工序扫码报工
     * @return 结果
     */
    public int insertProcessScanReport(ProcessScanReport processScanReport);

    /**
     * 修改工序扫码报工
     * 
     * @param processScanReport 工序扫码报工
     * @return 结果
     */
    public int updateProcessScanReport(ProcessScanReport processScanReport);

    /**
     * 删除工序扫码报工
     * 
     * @param id 工序扫码报工主键
     * @return 结果
     */
    public int deleteProcessScanReportById(Long id);

    /**
     * 批量删除工序扫码报工
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteProcessScanReportByIds(Long[] ids);

    default ProcessScanReport selectProcessScanReportByReportNo(String reportNo){
        return selectOne(new QueryWrapper<ProcessScanReport>().eq("report_no", reportNo));
    };
}
