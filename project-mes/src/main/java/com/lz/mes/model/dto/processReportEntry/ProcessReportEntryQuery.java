package com.lz.mes.model.dto.processReportEntry;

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
import com.lz.mes.model.domain.ProcessReportEntry;
/**
 * 工序报工数据录入Query对象 mes_process_report_entry
 *
 * @author YY
 * @date 2026-05-11
 */
@Data
public class ProcessReportEntryQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 报工编号 */
    private String reportNo;

    /** 工单编号 */
    private String workOrderNo;

    /** 工序名称 */
    private String processName;

    /** 物料名称 */
    private String materialName;

    /** 规格型号 */
    private String specification;

    /** 员工姓名 */
    private String employeeName;

    /** 班次 */
    private String shiftName;

    /** 质检结果 */
    private String qcResult;

    /** 质检状态 */
    private String qcStatus;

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
     * @param processReportEntryQuery 查询对象
     * @return ProcessReportEntry
     */
    public static ProcessReportEntry queryToObj(ProcessReportEntryQuery processReportEntryQuery) {
        if (processReportEntryQuery == null) {
            return null;
        }
        ProcessReportEntry processReportEntry = new ProcessReportEntry();
        BeanUtils.copyProperties(processReportEntryQuery, processReportEntry);
        return processReportEntry;
    }
}
