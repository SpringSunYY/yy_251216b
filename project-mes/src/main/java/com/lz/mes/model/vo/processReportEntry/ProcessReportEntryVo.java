package com.lz.mes.model.vo.processReportEntry;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.mes.model.domain.ProcessReportEntry;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 工序报工数据录入Vo对象 mes_process_report_entry
 *
 * @author YY
 * @date 2026-05-11
 */
@Data
public class ProcessReportEntryVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    private Long id;

    /**
     * 报工编号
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
     * 物料名称
     */
    private String materialName;

    /**
     * 规格型号
     */
    private String specification;

    /**
     * 单位
     */
    private String unit;

    /**
     * 计划数量
     */
    private BigDecimal plannedQty;

    /**
     * 完成数量
     */
    private BigDecimal completedQty;

    /**
     * 不良数量
     */
    private BigDecimal defectQty;

    /**
     * 不良原因
     */
    private String defectReason;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;

    /**
     * 工时
     */
    private Long durationMinutes;

    /**
     * 员工姓名
     */
    private String employeeName;

    /**
     * 班次
     */
    private String shiftName;

    /**
     * 质检结果
     */
    private String qcResult;

    /**
     * 质检状态
     */
    private String qcStatus;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建人
     */
    private Long userId;
    /**
     * 创建人名称
     */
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
     * @param processReportEntry ProcessReportEntry实体对象
     * @return ProcessReportEntryVo
     */
    public static ProcessReportEntryVo objToVo(ProcessReportEntry processReportEntry) {
        if (processReportEntry == null) {
            return null;
        }
        ProcessReportEntryVo processReportEntryVo = new ProcessReportEntryVo();
        BeanUtils.copyProperties(processReportEntry, processReportEntryVo);
        return processReportEntryVo;
    }
}
