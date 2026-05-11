package com.lz.mes.model.vo.processScanReport;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.mes.model.domain.ProcessScanReport;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 工序扫码报工Vo对象 mes_process_scan_report
 *
 * @author YY
 * @date 2026-05-11
 */
@Data
public class ProcessScanReportVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    private Long id;

    /**
     * 报工单号
     */
    private String reportNo;

    /**
     * 工单编号
     */
    private String workOrderNo;

    /**
     * 工序名称
     */
    private String processName;

    /**
     * 工位名称
     */
    private String workstationName;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 扫码条码
     */
    private String barcode;

    /**
     * 产品名称
     */
    private String productName;

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 序列号
     */
    private String serialNo;

    /**
     * 报工数量
     */
    private BigDecimal reportQty;

    /**
     * 合格数量
     */
    private BigDecimal qualifiedQty;

    /**
     * 不合格数量
     */
    private BigDecimal unqualifiedQty;

    /**
     * 报工状态
     */
    private String reportStatus;

    /**
     * 报工时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date reportTime;

    /**
     * 操作人
     */
    private String operatorName;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建人
     */
    private Long userId;
    private String userName;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;


    /**
     * 对象转封装类
     *
     * @param processScanReport ProcessScanReport实体对象
     * @return ProcessScanReportVo
     */
    public static ProcessScanReportVo objToVo(ProcessScanReport processScanReport) {
        if (processScanReport == null) {
            return null;
        }
        ProcessScanReportVo processScanReportVo = new ProcessScanReportVo();
        BeanUtils.copyProperties(processScanReport, processScanReportVo);
        return processScanReportVo;
    }
}
