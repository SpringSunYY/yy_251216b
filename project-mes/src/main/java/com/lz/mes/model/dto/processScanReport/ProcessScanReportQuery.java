package com.lz.mes.model.dto.processScanReport;

import java.util.Map;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.mes.model.domain.ProcessScanReport;
/**
 * 工序扫码报工Query对象 mes_process_scan_report
 *
 * @author YY
 * @date 2026-05-11
 */
@Data
public class ProcessScanReportQuery implements Serializable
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

    /** 产品名称 */
    private String productName;

    /** 批次号 */
    private String batchNo;

    /** 序列号 */
    private String serialNo;

    /** 报工状态 */
    private String reportStatus;

    /** 操作人 */
    private String operatorName;

    /** 创建人 */
    private Long userId;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param processScanReportQuery 查询对象
     * @return ProcessScanReport
     */
    public static ProcessScanReport queryToObj(ProcessScanReportQuery processScanReportQuery) {
        if (processScanReportQuery == null) {
            return null;
        }
        ProcessScanReport processScanReport = new ProcessScanReport();
        BeanUtils.copyProperties(processScanReportQuery, processScanReport);
        return processScanReport;
    }
}
