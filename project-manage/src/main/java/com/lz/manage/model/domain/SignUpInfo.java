package com.lz.manage.model.domain;

import java.io.Serializable;
import java.util.Map;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import com.lz.common.annotation.Excel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
/**
 * 报名对象 tb_sign_up_info
 *
 * @author YY
 * @date 2025-12-18
 */
@TableName("tb_sign_up_info")
@Data
public class SignUpInfo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 报名编号 */
    @Excel(name = "报名编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /** 项目 */
    @Excel(name = "项目")
    private Long projectId;

    /** 用户 */
    @Excel(name = "用户")
    private Long userId;

    /** 报名原因 */
    @Excel(name = "报名原因")
    private String reason;

    /** 报名时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "报名时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date signUpTime;

    /** 报名状态 */
    @Excel(name = "报名状态", dictType = "sign_up_status")
    private String signUpStatus;

    /** 审核用户 */
    @Excel(name = "审核用户")
    private Long auditUserId;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date auditTime;

    /** 审核原因 */
    @Excel(name = "审核原因")
    private String auditRemark;

    /** 描述 */
    @Excel(name = "描述")
    private String remark;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createTime;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updateTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
