package com.lz.manage.model.dto.signUpInfo;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.SignUpInfo;
/**
 * 报名Vo对象 tb_sign_up_info
 *
 * @author YY
 * @date 2025-12-18
 */
@Data
public class SignUpInfoInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 项目 */
    private Long projectId;

    /** 用户 */
    private Long userId;

    /** 报名原因 */
    private String reason;

    /** 报名时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date signUpTime;

    /** 报名状态 */
    private String signUpStatus;

    /** 审核用户 */
    private Long auditUserId;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date auditTime;

    /** 审核原因 */
    private String auditRemark;

    /** 描述 */
    private String remark;

    /**
     * 对象转封装类
     *
     * @param signUpInfoInsert 插入对象
     * @return SignUpInfoInsert
     */
    public static SignUpInfo insertToObj(SignUpInfoInsert signUpInfoInsert) {
        if (signUpInfoInsert == null) {
            return null;
        }
        SignUpInfo signUpInfo = new SignUpInfo();
        BeanUtils.copyProperties(signUpInfoInsert, signUpInfo);
        return signUpInfo;
    }
}
