package com.lz.mes.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.ThrowUtils;
import com.lz.common.utils.bean.BeanValidators;
import com.lz.common.utils.spring.SpringUtils;
import com.lz.mes.enums.MesReportStatusEnum;
import com.lz.mes.mapper.ProcessReportEntryMapper;
import com.lz.mes.mapper.ProcessScanReportMapper;
import com.lz.mes.model.domain.ProcessReportEntry;
import com.lz.mes.model.domain.ProcessScanReport;
import com.lz.mes.model.dto.processReportEntry.ProcessReportEntryQuery;
import com.lz.mes.model.vo.processReportEntry.ProcessReportEntryVo;
import com.lz.mes.service.IProcessReportEntryService;
import com.lz.system.service.ISysUserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import javax.validation.Validator;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 工序报工数据录入Service业务层处理
 *
 * @author YY
 * @date 2026-05-11
 */
@Service
public class ProcessReportEntryServiceImpl extends ServiceImpl<ProcessReportEntryMapper, ProcessReportEntry> implements IProcessReportEntryService {
    private static final Logger log = LoggerFactory.getLogger(ProcessReportEntryServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private ProcessReportEntryMapper processReportEntryMapper;

    @Resource
    private ProcessScanReportMapper processScanReportMapper;

    @Resource
    private ISysUserService userService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询工序报工数据录入
     *
     * @param id 工序报工数据录入主键
     * @return 工序报工数据录入
     */
    @Override
    public ProcessReportEntry selectProcessReportEntryById(Long id) {
        return processReportEntryMapper.selectProcessReportEntryById(id);
    }

    /**
     * 查询工序报工数据录入列表
     *
     * @param processReportEntry 工序报工数据录入
     * @return 工序报工数据录入
     */
    @Override
    public List<ProcessReportEntry> selectProcessReportEntryList(ProcessReportEntry processReportEntry) {
        List<ProcessReportEntry> processReportEntries = processReportEntryMapper.selectProcessReportEntryList(processReportEntry);
        for (ProcessReportEntry info : processReportEntries) {
            SysUser sysUser = userService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return processReportEntries;
    }

    /**
     * 新增工序报工数据录入
     *
     * @param processReportEntry 工序报工数据录入
     * @return 结果
     */
    @Override
    public int insertProcessReportEntry(ProcessReportEntry processReportEntry) {
        //先查询是否有这个工序报工数据录入
        ProcessScanReport processScanReportByReportNo = initEntry(processReportEntry);
        int i = processReportEntryMapper.insertProcessReportEntry(processReportEntry);
        //统计改工单数量
        updateReportData(processScanReportByReportNo);
        return i;
    }

    private ProcessScanReport initEntry(ProcessReportEntry processReportEntry) {
        ProcessScanReport processScanReportByReportNo = processScanReportMapper.selectProcessScanReportByReportNo(processReportEntry.getReportNo());
        ThrowUtils.throwIf(
                StringUtils.isNull(processScanReportByReportNo)
                || !MesReportStatusEnum.MES_REPORT_STATUS_0.getValue().equals(processScanReportByReportNo.getReportStatus()),
                "没有找到对应的报工单,或者工单已完成");
        //完成数量不能大于计划数量
        ThrowUtils.throwIf(processReportEntry.getPlannedQty().compareTo(processReportEntry.getCompletedQty()) < 0, "完成数量不能大于计划数量");
        //不合格数量=计划数量-完成数量
        processReportEntry.setDefectQty(processReportEntry.getPlannedQty().subtract(processReportEntry.getCompletedQty()));

        processReportEntry.setProcessName(processScanReportByReportNo.getProcessName());
        processReportEntry.setWorkOrderNo(processScanReportByReportNo.getWorkOrderNo());
        processReportEntry.setUserId(SecurityUtils.getUserId());
        processReportEntry.setCreateTime(DateUtils.getNowDate());
        return processScanReportByReportNo;
    }

    /**
     * 修改工序报工数据录入
     *
     * @param processReportEntry 工序报工数据录入
     * @return 结果
     */
    @Override
    public int updateProcessReportEntry(ProcessReportEntry processReportEntry) {
        ProcessScanReport processScanReport = initEntry(processReportEntry);
        int i = processReportEntryMapper.updateProcessReportEntry(processReportEntry);
        //统计改工单数量
        updateReportData(processScanReport);
        return i;
    }

    private void updateReportData(ProcessScanReport processScanReportByReportNo) {
        List<ProcessReportEntry> processReportEntries = processReportEntryMapper.selectProcessReportEntryListByReportNo(processScanReportByReportNo);
        //计算总的计划数、完成数、不合格数
        BigDecimal planedQty = new BigDecimal(0);
        BigDecimal completedQty = new BigDecimal(0);
        BigDecimal defectQty = new BigDecimal(0);
        for (ProcessReportEntry processReportEntry1 : processReportEntries) {
            planedQty = planedQty.add(processReportEntry1.getPlannedQty());
            completedQty = completedQty.add(processReportEntry1.getCompletedQty());
            defectQty = defectQty.add(processReportEntry1.getDefectQty());
        }
        processScanReportByReportNo.setReportQty(planedQty);
        processScanReportByReportNo.setQualifiedQty(completedQty);
        processScanReportByReportNo.setUnqualifiedQty(defectQty);
        processScanReportMapper.updateProcessScanReport(processScanReportByReportNo);
    }

    /**
     * 批量删除工序报工数据录入
     *
     * @param ids 需要删除的工序报工数据录入主键
     * @return 结果
     */
    @Override
    public int deleteProcessReportEntryByIds(Long[] ids) {
        return processReportEntryMapper.deleteProcessReportEntryByIds(ids);
    }

    /**
     * 删除工序报工数据录入信息
     *
     * @param id 工序报工数据录入主键
     * @return 结果
     */
    @Override
    public int deleteProcessReportEntryById(Long id) {
        return processReportEntryMapper.deleteProcessReportEntryById(id);
    }

    //endregion
    @Override
    public QueryWrapper<ProcessReportEntry> getQueryWrapper(ProcessReportEntryQuery processReportEntryQuery) {
        QueryWrapper<ProcessReportEntry> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = processReportEntryQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = processReportEntryQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String reportNo = processReportEntryQuery.getReportNo();
        queryWrapper.eq(StringUtils.isNotEmpty(reportNo), "report_no", reportNo);

        String workOrderNo = processReportEntryQuery.getWorkOrderNo();
        queryWrapper.eq(StringUtils.isNotEmpty(workOrderNo), "work_order_no", workOrderNo);

        String processName = processReportEntryQuery.getProcessName();
        queryWrapper.like(StringUtils.isNotEmpty(processName), "process_name", processName);

        String materialName = processReportEntryQuery.getMaterialName();
        queryWrapper.like(StringUtils.isNotEmpty(materialName), "material_name", materialName);

        String specification = processReportEntryQuery.getSpecification();
        queryWrapper.eq(StringUtils.isNotEmpty(specification), "specification", specification);

        String employeeName = processReportEntryQuery.getEmployeeName();
        queryWrapper.like(StringUtils.isNotEmpty(employeeName), "employee_name", employeeName);

        String shiftName = processReportEntryQuery.getShiftName();
        queryWrapper.like(StringUtils.isNotEmpty(shiftName), "shift_name", shiftName);

        String qcResult = processReportEntryQuery.getQcResult();
        queryWrapper.eq(StringUtils.isNotEmpty(qcResult), "qc_result", qcResult);

        String qcStatus = processReportEntryQuery.getQcStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(qcStatus), "qc_status", qcStatus);

        Long userId = processReportEntryQuery.getUserId();
        queryWrapper.eq(StringUtils.isNotNull(userId), "user_id", userId);

        Date createTime = processReportEntryQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<ProcessReportEntryVo> convertVoList(List<ProcessReportEntry> processReportEntryList) {
        if (StringUtils.isEmpty(processReportEntryList)) {
            return Collections.emptyList();
        }
        return processReportEntryList.stream().map(ProcessReportEntryVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入工序报工数据录入数据
     *
     * @param processReportEntryList 工序报工数据录入数据列表
     * @return 结果
     */
    @Override
    public String importProcessReportEntryData(List<ProcessReportEntry> processReportEntryList, Long userId, String operName) {
        if (StringUtils.isNull(processReportEntryList) || processReportEntryList.isEmpty()) {
            throw new ServiceException("导入工序报工数据录入数据不能为空！");
        }
        //提取所有的报工单No
        Set<String> reportNoSet = new HashSet<>();
        for (int i = 0; i < processReportEntryList.size(); i++) {
            int index = i+1;
            ProcessReportEntry processReportEntry = processReportEntryList.get(i);
            if (StringUtils.isEmpty(processReportEntry.getReportNo())) {
                throw new ServiceException("第" + index + "行报工单编号不能为空！");
            }
            reportNoSet.add(processReportEntry.getReportNo());

            //完成数量不能大于计划数量
            ThrowUtils.throwIf(processReportEntry.getPlannedQty().compareTo(processReportEntry.getCompletedQty()) < 0, "完成数量不能大于计划数量");
            //不合格数量=计划数量-完成数量
            processReportEntry.setDefectQty(processReportEntry.getPlannedQty().subtract(processReportEntry.getCompletedQty()));

        }

        //查询到所有的no
        List<ProcessScanReport> processScanReportList = processScanReportMapper.selectList(
                new LambdaQueryWrapper<ProcessScanReport>()
                        .in(ProcessScanReport::getReportNo, reportNoSet));
        //对比no,查看哪个不存在,如果又不存在直接抛出异常
        Set<String> noSet = processScanReportList.stream().map(ProcessScanReport::getReportNo).collect(Collectors.toSet());
        // 找出提交的数据中哪些编号在数据库中不存在
        Set<String> notExistNos = new HashSet<>(reportNoSet);
        notExistNos.removeAll(noSet);

        if (!notExistNos.isEmpty()){
            String notExistNosStr = String.join("、", notExistNos);
            throw new ServiceException(StringUtils.format("以下报工单编号不存在：{}", notExistNosStr));
        }

        //根据no转为map
        Map<String, ProcessScanReport> processScanReportMap = processScanReportList.stream().collect(Collectors.toMap(ProcessScanReport::getReportNo, processScanReport -> processScanReport));


        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (ProcessReportEntry processReportEntry : processReportEntryList) {
            try {
                // 验证是否存在这个工序报工数据录入
                Long id = processReportEntry.getId();
                ProcessReportEntry processReportEntryExist = null;
                if (StringUtils.isNotNull(id)) {
                    processReportEntryExist = processReportEntryMapper.selectProcessReportEntryById(id);
                }
                processReportEntry.setProcessName(processScanReportMap.get(processReportEntry.getReportNo()).getProcessName());
                processReportEntry.setWorkOrderNo(processScanReportMap.get(processReportEntry.getReportNo()).getWorkOrderNo());
                if (StringUtils.isNull(processReportEntryExist)) {
                    BeanValidators.validateWithException(validator, processReportEntry);

                    processReportEntry.setUserId(userId);
                    processReportEntry.setCreateTime(DateUtils.getNowDate());
                    processReportEntryMapper.insertProcessReportEntry(processReportEntry);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>").append(successNum).append("、工序报工数据录入 ").append(idStr).append(" 导入成功");
                } else{
                    BeanValidators.validateWithException(validator, processReportEntry);
                    processReportEntry.setUpdateTime(DateUtils.getNowDate());
                    processReportEntryMapper.updateProcessReportEntry(processReportEntry);
                    successNum++;
                    successMsg.append("<br/>").append(successNum).append("、工序报工数据录入 ").append(id.toString()).append(" 更新成功");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = processReportEntry.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、工序报工数据录入 " + idStr + " 导入失败：";
                failureMsg.append(msg).append(e.getMessage());
                log.error(msg, e);
            }
        }
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        //更新no
        for (ProcessScanReport processScanReport : processScanReportList) {
            this.updateReportData(processScanReport);
        }
        return successMsg.toString();
    }

}
