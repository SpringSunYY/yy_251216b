package com.lz.mes.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Getter
public enum MesReportStatusEnum {

    MES_REPORT_STATUS_1("1", "已完成"),
    MES_REPORT_STATUS_0("0", "未完成");

    private final String value;
    private final String label;

    MesReportStatusEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    private static final Map<String, MesReportStatusEnum> VALUE_TO_ENUM = new HashMap<>();

    static {
        for (MesReportStatusEnum item : values()) {
            VALUE_TO_ENUM.put(item.value, item);
        }
    }

    public static Optional<MesReportStatusEnum> getEnumByValue(String value) {
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(VALUE_TO_ENUM.get(value));
    }
}