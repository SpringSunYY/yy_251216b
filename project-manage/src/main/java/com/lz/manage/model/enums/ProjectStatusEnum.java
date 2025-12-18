package com.lz.manage.model.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * 项目状态 枚举
 * 对应字典类型：project_status
 */
@Getter
public enum ProjectStatusEnum {

    /** 待开始 */
    PROJECT_STATUS_0("0", "待开始"),

    /** 进行中 */
    PROJECT_STATUS_1("1", "进行中"),

    /** 已结束 */
    PROJECT_STATUS_2("2", "已结束");

    private static final Map<String, ProjectStatusEnum> VALUE_TO_ENUM = new HashMap<>();

    static {
        for (ProjectStatusEnum item : values()) {
            VALUE_TO_ENUM.put(item.value, item);
        }
    }

    private final String value;
    private final String label;

    ProjectStatusEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    /**
     * 根据 value 获取对应的枚举对象
     *
     * @param value 枚举的值
     * @return 对应的枚举对象（Optional 包装）
     */
    public static Optional<ProjectStatusEnum> getEnumByValue(String value) {
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(VALUE_TO_ENUM.get(value));
    }
}
