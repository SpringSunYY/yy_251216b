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
 * 工序报工数据录入对象 mes_process_report_entry
 *
 * @author YY
 * @date 2026-05-11
 */
@TableName("mes_process_report_entry")
@Data
public class ProcessReportEntry implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @Excel(name = "编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 报工编号
     */
    @Excel(name = "报工编号")
    private String reportNo;

    /**
     * 工单编号
     */
    @Excel(name = "工单编号", type = Excel.Type.EXPORT)
    private String workOrderNo;

    /**
     * 工序名称
     */
    @Excel(name = "工序名称", type = Excel.Type.EXPORT)
    private String processName;

    /**
     * 物料名称
     */
    @Excel(name = "物料名称")
    private String materialName;

    /**
     * 规格型号
     */
    @Excel(name = "规格型号")
    private String specification;

    /**
     * 单位
     */
    @Excel(name = "单位")
    private String unit;

    /**
     * 计划数量
     */
    @Excel(name = "计划数量")
    private BigDecimal plannedQty;

    /**
     * 完成数量
     */
    @Excel(name = "完成数量")
    private BigDecimal completedQty;

    /**
     * 不良数量
     */
    @Excel(name = "不良数量")
    private BigDecimal defectQty;

    /**
     * 不良原因
     */
    @Excel(name = "不良原因")
    private String defectReason;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endTime;

    /**
     * 工时
     */
    @Excel(name = "工时")
    private Long durationMinutes;

    /**
     * 员工姓名
     */
    @Excel(name = "员工姓名")
    private String employeeName;

    /**
     * 班次
     */
    @Excel(name = "班次")
    private String shiftName;

    /**
     * 质检结果
     */
    @Excel(name = "质检结果", dictType = "mes_qc_result")
    private String qcResult;

    /**
     * 质检状态
     */
    @Excel(name = "质检状态", dictType = "mes_qc_status")
    private String qcStatus;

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
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd", type = Excel.Type.EXPORT)
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd", type = Excel.Type.EXPORT)
    private Date updateTime;

    /**
     * 请求参数
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
