package com.lz.manage.mapper;

import com.lz.manage.model.statistics.po.StatisticsPo;
import org.apache.ibatis.annotations.Param;

import java.util.ArrayList;
import java.util.List;

public interface StatisticsMapper {
    List<StatisticsPo> signUpStatistics(@Param("projectIds") ArrayList<Long> projectIds);
}
