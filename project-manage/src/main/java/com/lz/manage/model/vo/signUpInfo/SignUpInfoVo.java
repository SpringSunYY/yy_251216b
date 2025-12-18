package com.lz.manage.model.vo.signUpInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.SignUpInfo;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 报名Vo对象 tb_sign_up_info
 *
 * @author YY
 * @date 2025-12-18
 */
@Data
public class SignUpInfoVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 报名编号
     */
    private Long id;

    /**
     * 项目
     */
    private Long projectId;
    private String projectName;

    /**
     * 用户
     */
    private Long userId;
    private String userName;

    /**
     * 报名原因
     */
    private String reason;

    /**
     * 报名时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date signUpTime;

    /**
     * 报名状态
     */
    private String signUpStatus;

    /**
     * 审核用户
     */
    private Long auditUserId;
    private String auditUserName;

    /**
     * 审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date auditTime;

    /**
     * 审核原因
     */
    private String auditRemark;

    /**
     * 描述
     */
    private String remark;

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
     * @param signUpInfo SignUpInfo实体对象
     * @return SignUpInfoVo
     */
    public static SignUpInfoVo objToVo(SignUpInfo signUpInfo) {
        if (signUpInfo == null) {
            return null;
        }
        SignUpInfoVo signUpInfoVo = new SignUpInfoVo();
        BeanUtils.copyProperties(signUpInfo, signUpInfoVo);
        return signUpInfoVo;
    }
}
