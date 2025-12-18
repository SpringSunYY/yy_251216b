package com.lz.manage.service;

import com.lz.manage.model.domain.ProjectInfo;
import com.lz.manage.model.statistics.vo.BarStatisticsVo;
import com.lz.manage.model.statistics.vo.PieStatisticsVo;

import java.util.List;

/**
 * 统计
 *
 * @Project: Project
 * @Author: YY
 * @CreateTime: 2025-12-18  17:24
 * @Version: 1.0
 */
public interface IStatisticsService {
    /**
     * 项目统计
     *
     * @param projectInfo 项目信息
     * @return 项目统计
     */
    List<PieStatisticsVo> projectStatistics(ProjectInfo projectInfo);

    BarStatisticsVo signUpStatistics(ProjectInfo projectInfo);
}
