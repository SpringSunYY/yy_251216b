package com.lz.mes.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.lz.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.Map;

/**
 * 工序扫码报工对象 mes_process_scan_report
 *
 * @author YY
 * @date 2026-05-11
 */
@TableName("mes_process_scan_report")
@Data
public class ProcessScanReport implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @Excel(name = "编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 报工单号
     */
    @Excel(name = "报工单号")
    private String reportNo;

    /**
     * 工单编号
     */
    @Excel(name = "工单编号")
    private String workOrderNo;

    /**
     * 工序名称
     */
    @Excel(name = "工序名称")
    private String processName;

    /**
     * 工位名称
     */
    @Excel(name = "工位名称")
    private String workstationName;

    /**
     * 设备名称
     */
    @Excel(name = "设备名称")
    private String equipmentName;

    /**
     * 扫码条码
     */
    @Excel(name = "扫码条码")
    private String barcode;

    /**
     * 产品名称
     */
    @Excel(name = "产品名称")
    private String productName;

    /**
     * 批次号
     */
    @Excel(name = "批次号")
    private String batchNo;

    /**
     * 序列号
     */
    @Excel(name = "序列号")
    private String serialNo;

    /**
     * 报工数量
     */
    @Excel(name = "报工数量", type = Excel.Type.EXPORT)
    private BigDecimal reportQty;

    /**
     * 合格数量
     */
    @Excel(name = "合格数量", type = Excel.Type.EXPORT)
    private BigDecimal qualifiedQty;

    /**
     * 不合格数量
     */
    @Excel(name = "不合格数量", type = Excel.Type.EXPORT)
    private BigDecimal unqualifiedQty;

    /**
     * 报工状态
     */
    @Excel(name = "报工状态", dictType = "mes_report_status")
    private String reportStatus;

    /**
     * 报工时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "报工时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportTime;

    /**
     * 操作人
     */
    @Excel(name = "操作人")
    private String operatorName;

    /**
     * 备注
     */
    @Excel(name = "备注")
    private String remark;

    /**
     * 创建人
     */
    @Excel(name = "创建人", readConverterExp = "创建人", type = Excel.Type.EXPORT)
    private Long userId;
    @Excel(name = "创建人", readConverterExp = "创建人", type = Excel.Type.EXPORT)
    @TableField(exist = false)
    private String userName;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd",type = Excel.Type.EXPORT)
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd",type = Excel.Type.EXPORT)
    private Date updateTime;

    /**
     * 请求参数
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
