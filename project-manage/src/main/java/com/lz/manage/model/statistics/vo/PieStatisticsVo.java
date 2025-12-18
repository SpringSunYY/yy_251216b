package com.lz.manage.model.statistics.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 饼图统计VO
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PieStatisticsVo {
    private String name;
    private Long value;
}
