package com.lz.mes.service;

import java.util.List;
import com.lz.mes.model.domain.ProcessScanReport;
import com.lz.mes.model.vo.processScanReport.ProcessScanReportVo;
import com.lz.mes.model.dto.processScanReport.ProcessScanReportQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 工序扫码报工Service接口
 * 
 * @author YY
 * @date 2026-05-11
 */
public interface IProcessScanReportService extends IService<ProcessScanReport>
{
    //region mybatis代码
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
     * 批量删除工序扫码报工
     * 
     * @param ids 需要删除的工序扫码报工主键集合
     * @return 结果
     */
    public int deleteProcessScanReportByIds(Long[] ids);

    /**
     * 删除工序扫码报工信息
     * 
     * @param id 工序扫码报工主键
     * @return 结果
     */
    public int deleteProcessScanReportById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param processScanReportQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<ProcessScanReport> getQueryWrapper(ProcessScanReportQuery processScanReportQuery);

    /**
     * 转换vo
     *
     * @param processScanReportList ProcessScanReport集合
     * @return ProcessScanReportVO集合
     */
    List<ProcessScanReportVo> convertVoList(List<ProcessScanReport> processScanReportList);

    /**
     * 导入工序扫码报工数据
     *
     * @param processScanReportList 工序扫码报工数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    public String importProcessScanReportData(List<ProcessScanReport> processScanReportList, Boolean isUpdateSupport, String operName);
}
