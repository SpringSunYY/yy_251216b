package com.lz.manage.model.dto.signUpInfo;

import java.util.Map;
import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.manage.model.domain.SignUpInfo;
/**
 * 报名Query对象 tb_sign_up_info
 *
 * @author YY
 * @date 2025-12-18
 */
@Data
public class SignUpInfoQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 报名编号 */
    private Long id;

    /** 项目 */
    private Long projectId;

    /** 用户 */
    private Long userId;

    /** 报名状态 */
    private String signUpStatus;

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
     * @param signUpInfoQuery 查询对象
     * @return SignUpInfo
     */
    public static SignUpInfo queryToObj(SignUpInfoQuery signUpInfoQuery) {
        if (signUpInfoQuery == null) {
            return null;
        }
        SignUpInfo signUpInfo = new SignUpInfo();
        BeanUtils.copyProperties(signUpInfoQuery, signUpInfo);
        return signUpInfo;
    }
}
