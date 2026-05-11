package com.lz.mes.model.dto.processScanReport;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.mes.model.domain.ProcessScanReport;
/**
 * 工序扫码报工Vo对象 mes_process_scan_report
 *
 * @author YY
 * @date 2026-05-11
 */
@Data
public class ProcessScanReportEdit implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 报工单号 */
    private String reportNo;

    /** 工单编号 */
    private String workOrderNo;

    /** 工序名称 */
    private String processName;

    /** 工位名称 */
    private String workstationName;

    /** 设备名称 */
    private String equipmentName;

    /** 扫码条码 */
    private String barcode;

    /** 产品名称 */
    private String productName;

    /** 批次号 */
    private String batchNo;

    /** 序列号 */
    private String serialNo;

    /** 报工数量 */
    private BigDecimal reportQty;

    /** 合格数量 */
    private BigDecimal qualifiedQty;

    /** 不合格数量 */
    private BigDecimal unqualifiedQty;

    /** 报工状态 */
    private String reportStatus;

    /** 报工时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date reportTime;

    /** 操作人 */
    private String operatorName;

    /** 备注 */
    private String remark;

    /**
     * 对象转封装类
     *
     * @param processScanReportEdit 编辑对象
     * @return ProcessScanReport
     */
    public static ProcessScanReport editToObj(ProcessScanReportEdit processScanReportEdit) {
        if (processScanReportEdit == null) {
            return null;
        }
        ProcessScanReport processScanReport = new ProcessScanReport();
        BeanUtils.copyProperties(processScanReportEdit, processScanReport);
        return processScanReport;
    }
}
