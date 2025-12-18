package com.lz.manage.model.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 报名状态 枚举
 * 对应字典类型：sign_up_status
 */
@Getter
public enum SignUpStatusEnum {

    /** 待审核 */
    SIGN_UP_STATUS_0("0", "待审核"),

    /** 审核通过 */
    SIGN_UP_STATUS_1("1", "审核通过"),

    /** 拒绝 */
    SIGN_UP_STATUS_2("2", "拒绝");

    private static final Map<String, SignUpStatusEnum> VALUE_TO_ENUM = new HashMap<>();

    static {
        for (SignUpStatusEnum item : values()) {
            VALUE_TO_ENUM.put(item.value, item);
        }
    }

    private final String value;
    private final String label;

    SignUpStatusEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    /**
     * 根据 value 获取对应的枚举对象
     *
     * @param value 枚举的值
     * @return 对应的枚举对象（Optional 包装）
     */
    public static Optional<SignUpStatusEnum> getEnumByValue(String value) {
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(VALUE_TO_ENUM.get(value));
    }
}
