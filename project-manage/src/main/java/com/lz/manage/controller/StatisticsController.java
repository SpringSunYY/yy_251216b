package com.lz.manage.controller;

import com.lz.common.core.controller.BaseController;
import com.lz.common.core.domain.AjaxResult;
import com.lz.manage.model.domain.ProjectInfo;
import com.lz.manage.model.dto.projectInfo.ProjectInfoQuery;
import com.lz.manage.service.IStatisticsService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 统计
 *
 * @Project: Project
 * @Author: YY
 * @CreateTime: 2025-12-18  17:23
 * @Version: 1.0
 */
@RestController
@RequestMapping("/manage/statistics")
public class StatisticsController extends BaseController {

    @Resource
    private IStatisticsService statisticsService;

    @PreAuthorize("@ss.hasPermi('manage:statistics')")
    @GetMapping("/project")
    public AjaxResult projectStatistics(ProjectInfoQuery projectInfoQuery) {
        ProjectInfo projectInfo = ProjectInfoQuery.queryToObj(projectInfoQuery);
        return success(statisticsService.projectStatistics(projectInfo));
    }

    @PreAuthorize("@ss.hasPermi('manage:statistics')")
    @GetMapping("/signUp")
    public AjaxResult signUpStatistics(ProjectInfoQuery projectInfoQuery) {
        ProjectInfo projectInfo = ProjectInfoQuery.queryToObj(projectInfoQuery);
        return success(statisticsService.signUpStatistics(projectInfo));
    }
}
