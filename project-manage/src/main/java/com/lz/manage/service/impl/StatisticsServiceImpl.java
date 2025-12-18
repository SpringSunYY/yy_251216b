package com.lz.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.lz.common.utils.StringUtils;
import com.lz.manage.mapper.StatisticsMapper;
import com.lz.manage.model.domain.ProjectInfo;
import com.lz.manage.model.domain.SignUpInfo;
import com.lz.manage.model.enums.SignUpStatusEnum;
import com.lz.manage.model.statistics.po.StatisticsPo;
import com.lz.manage.model.statistics.vo.BarStatisticsVo;
import com.lz.manage.model.statistics.vo.PieStatisticsVo;
import com.lz.manage.service.IProjectInfoService;
import com.lz.manage.service.ISignUpInfoService;
import com.lz.manage.service.IStatisticsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 统计
 *
 * @Project: Project
 * @Author: YY
 * @CreateTime: 2025-12-18  17:24
 * @Version: 1.0
 */
@Service
public class StatisticsServiceImpl implements IStatisticsService {
    @Resource
    private IProjectInfoService projectInfoService;

    @Resource
    private ISignUpInfoService signUpInfoService;

    @Resource
    private StatisticsMapper statisticsMapper;

    @Override
    public List<PieStatisticsVo> projectStatistics(ProjectInfo projectInfo) {
        //按条件查询到数据
        List<ProjectInfo> projectInfoList = projectInfoService.selectProjectInfoList(projectInfo);
        ArrayList<PieStatisticsVo> pieStatisticsVos = new ArrayList<>();
        if (StringUtils.isEmpty(projectInfoList)) {
            return pieStatisticsVos;
        }
        //创建结果对象
        Long totalSignUp = 0L;
        Long passTotalSignUp = 0L;
        ArrayList<Long> projectIds = new ArrayList<>();
        for (ProjectInfo info : projectInfoList) {
            projectIds.add(info.getId());
            passTotalSignUp += info.getCurrentNumber();
        }
        totalSignUp = signUpInfoService.count(new LambdaQueryWrapper<SignUpInfo>()
                .in(SignUpInfo::getProjectId, projectIds).ne(SignUpInfo::getSignUpStatus, SignUpStatusEnum.SIGN_UP_STATUS_1.getValue()));
        pieStatisticsVos.add(new PieStatisticsVo("报名数", totalSignUp));
        pieStatisticsVos.add(new PieStatisticsVo("通过数", passTotalSignUp));
        return pieStatisticsVos;
    }

    @Override
    public BarStatisticsVo signUpStatistics(ProjectInfo projectInfo) {
        //按条件查询到数据
        List<ProjectInfo> projectInfoList = projectInfoService.selectProjectInfoList(projectInfo);
        if (StringUtils.isEmpty(projectInfoList)) {
            return new BarStatisticsVo();
        }
        //创建结果对象
        ArrayList<Long> projectIds = new ArrayList<>();
        for (ProjectInfo info : projectInfoList) {
            projectIds.add(info.getId());
        }
        //创建结果对象
        //根据查询条件获取到每天报名人数
        List<StatisticsPo> statisticsPo = statisticsMapper.signUpStatistics(projectIds);
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Long> values = new ArrayList<>();
        for (StatisticsPo po : statisticsPo) {
            names.add(po.getName());
            values.add(po.getValue());
        }
        return new BarStatisticsVo(names, values);
    }
}
