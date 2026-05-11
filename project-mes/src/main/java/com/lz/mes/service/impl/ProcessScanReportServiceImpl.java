package com.lz.mes.service.impl;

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
import com.lz.mes.mapper.ProcessScanReportMapper;
import com.lz.mes.model.domain.ProcessScanReport;
import com.lz.mes.model.dto.processScanReport.ProcessScanReportQuery;
import com.lz.mes.model.vo.processScanReport.ProcessScanReportVo;
import com.lz.mes.service.IProcessScanReportService;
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
 * 工序扫码报工Service业务层处理
 *
 * @author YY
 * @date 2026-05-11
 */
@Service
public class ProcessScanReportServiceImpl extends ServiceImpl<ProcessScanReportMapper, ProcessScanReport> implements IProcessScanReportService {
    private static final Logger log = LoggerFactory.getLogger(ProcessScanReportServiceImpl.class);

    /**
     * 导入用户数据校验器
     */
    private static Validator validator;

    @Resource
    private ProcessScanReportMapper processScanReportMapper;

    @Resource
    private ISysUserService userService;

    {
        validator = SpringUtils.getBean(Validator.class);
    }

    //region mybatis代码

    /**
     * 查询工序扫码报工
     *
     * @param id 工序扫码报工主键
     * @return 工序扫码报工
     */
    @Override
    public ProcessScanReport selectProcessScanReportById(Long id) {
        return processScanReportMapper.selectProcessScanReportById(id);
    }

    /**
     * 查询工序扫码报工列表
     *
     * @param processScanReport 工序扫码报工
     * @return 工序扫码报工
     */
    @Override
    public List<ProcessScanReport> selectProcessScanReportList(ProcessScanReport processScanReport) {
        List<ProcessScanReport> processScanReports = processScanReportMapper.selectProcessScanReportList(processScanReport);
        for (ProcessScanReport info : processScanReports) {
            SysUser sysUser = userService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return processScanReports;
    }

    /**
     * 新增工序扫码报工
     *
     * @param processScanReport 工序扫码报工
     * @return 结果
     */
    @Override
    public int insertProcessScanReport(ProcessScanReport processScanReport) {
        //根据编号查询，编号唯一
        ProcessScanReport processScanReportByReportNo = processScanReportMapper.selectProcessScanReportByReportNo(processScanReport.getReportNo());
        ThrowUtils.throwIf(processScanReportByReportNo != null, "编号已存在");

        //合格数量
        processScanReport.setUnqualifiedQty(BigDecimal.valueOf(0));
        processScanReport.setQualifiedQty(BigDecimal.valueOf(0));
        processScanReport.setReportQty(BigDecimal.valueOf(0));
        processScanReport.setUserId(SecurityUtils.getUserId());
        processScanReport.setCreateTime(DateUtils.getNowDate());
        return processScanReportMapper.insertProcessScanReport(processScanReport);
    }

    /**
     * 修改工序扫码报工
     *
     * @param processScanReport 工序扫码报工
     * @return 结果
     */
    @Override
    public int updateProcessScanReport(ProcessScanReport processScanReport) {

        //根据编号查询，编号唯一
        ProcessScanReport processScanReportByReportNo = processScanReportMapper.selectProcessScanReportByReportNo(processScanReport.getReportNo());
        ThrowUtils.throwIf(processScanReportByReportNo != null
                           && !processScanReportByReportNo.getId().equals(processScanReport.getId()),
                "编号已存在");


        //合格数量不能大于报工数量
        ThrowUtils.throwIf(
                processScanReport.getQualifiedQty().compareTo(processScanReport.getReportQty()) > 0,
                "合格数量不能大于报工数量");
        //不合格数量等于报工数量-合格数量
        processScanReport.setUnqualifiedQty(processScanReport.getReportQty().subtract(processScanReport.getQualifiedQty()));

        processScanReport.setUpdateTime(DateUtils.getNowDate());
        return processScanReportMapper.updateProcessScanReport(processScanReport);
    }

    /**
     * 批量删除工序扫码报工
     *
     * @param ids 需要删除的工序扫码报工主键
     * @return 结果
     */
    @Override
    public int deleteProcessScanReportByIds(Long[] ids) {
        return processScanReportMapper.deleteProcessScanReportByIds(ids);
    }

    /**
     * 删除工序扫码报工信息
     *
     * @param id 工序扫码报工主键
     * @return 结果
     */
    @Override
    public int deleteProcessScanReportById(Long id) {
        return processScanReportMapper.deleteProcessScanReportById(id);
    }

    //endregion
    @Override
    public QueryWrapper<ProcessScanReport> getQueryWrapper(ProcessScanReportQuery processScanReportQuery) {
        QueryWrapper<ProcessScanReport> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = processScanReportQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long id = processScanReportQuery.getId();
        queryWrapper.eq(StringUtils.isNotNull(id), "id", id);

        String reportNo = processScanReportQuery.getReportNo();
        queryWrapper.eq(StringUtils.isNotEmpty(reportNo), "report_no", reportNo);

        String workOrderNo = processScanReportQuery.getWorkOrderNo();
        queryWrapper.eq(StringUtils.isNotEmpty(workOrderNo), "work_order_no", workOrderNo);

        String processName = processScanReportQuery.getProcessName();
        queryWrapper.like(StringUtils.isNotEmpty(processName), "process_name", processName);

        String workstationName = processScanReportQuery.getWorkstationName();
        queryWrapper.like(StringUtils.isNotEmpty(workstationName), "workstation_name", workstationName);

        String equipmentName = processScanReportQuery.getEquipmentName();
        queryWrapper.like(StringUtils.isNotEmpty(equipmentName), "equipment_name", equipmentName);

        String productName = processScanReportQuery.getProductName();
        queryWrapper.like(StringUtils.isNotEmpty(productName), "product_name", productName);

        String batchNo = processScanReportQuery.getBatchNo();
        queryWrapper.eq(StringUtils.isNotEmpty(batchNo), "batch_no", batchNo);

        String serialNo = processScanReportQuery.getSerialNo();
        queryWrapper.eq(StringUtils.isNotEmpty(serialNo), "serial_no", serialNo);

        String reportStatus = processScanReportQuery.getReportStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(reportStatus), "report_status", reportStatus);

        String operatorName = processScanReportQuery.getOperatorName();
        queryWrapper.like(StringUtils.isNotEmpty(operatorName), "operator_name", operatorName);

        Long userId = processScanReportQuery.getUserId();
        queryWrapper.eq(StringUtils.isNotNull(userId), "user_id", userId);

        Date createTime = processScanReportQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<ProcessScanReportVo> convertVoList(List<ProcessScanReport> processScanReportList) {
        if (StringUtils.isEmpty(processScanReportList)) {
            return Collections.emptyList();
        }
        return processScanReportList.stream().map(ProcessScanReportVo::objToVo).collect(Collectors.toList());
    }

    /**
     * 导入工序扫码报工数据
     *
     * @param processScanReportList 工序扫码报工数据列表
     * @return 结果
     */
    @Override
    public String importProcessScanReportData(List<ProcessScanReport> processScanReportList, Long userId, String username) {
        if (StringUtils.isNull(processScanReportList) || processScanReportList.isEmpty()) {
            throw new ServiceException("导入工序扫码报工数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        for (ProcessScanReport processScanReport : processScanReportList) {
            try {
                // 验证是否存在这个工序扫码报工
                Long id = processScanReport.getId();
                ProcessScanReport processScanReportExist = null;
                if (StringUtils.isNotNull(id)) {
                    processScanReportExist = processScanReportMapper.selectProcessScanReportById(id);
                }
                if (StringUtils.isNull(processScanReportExist)) {
                    BeanValidators.validateWithException(validator, processScanReport);
                    //查询编号是否存在
                    ProcessScanReport processScanReportByReportNo = processScanReportMapper.selectProcessScanReportByReportNo(processScanReport.getReportNo());
                    if (StringUtils.isNotNull(processScanReportByReportNo)) {
                        failureNum++;
                        failureMsg.append("<br/>").append(failureNum).append("、编号 ").append(processScanReport.getReportNo()).append(" 已存在");
                        continue;
                    }
                    processScanReport.setCreateTime(DateUtils.getNowDate());
                    processScanReport.setUserId(userId);
                    processScanReportMapper.insertProcessScanReport(processScanReport);
                    successNum++;
                    String idStr = StringUtils.isNotNull(id) ? id.toString() : "新记录";
                    successMsg.append("<br/>").append(successNum).append("、工序扫码报工 ").append(idStr).append(" 导入成功");
                } else {
                    BeanValidators.validateWithException(validator, processScanReport);
                    //查询编号是否存在
                    ProcessScanReport processScanReportByReportNo = processScanReportMapper.selectProcessScanReportByReportNo(processScanReport.getReportNo());
                    if (StringUtils.isNotNull(processScanReportByReportNo) && !processScanReportByReportNo.getId().equals(processScanReport.getId())) {
                        failureNum++;
                        failureMsg.append("<br/>").append(failureNum).append("、编号 ").append(processScanReport.getReportNo()).append(" 已存在");
                        continue;
                    }
                    processScanReport.setUpdateTime(DateUtils.getNowDate());
                    processScanReportMapper.updateProcessScanReport(processScanReport);
                    successNum++;
                    successMsg.append("<br/>").append(successNum).append("、工序扫码报工 ").append(id.toString()).append(" 更新成功");
                }
            } catch (Exception e) {
                failureNum++;
                Long id = processScanReport.getId();
                String idStr = StringUtils.isNotNull(id) ? id.toString() : "未知";
                String msg = "<br/>" + failureNum + "、工序扫码报工 " + idStr + " 导入失败：";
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
        return successMsg.toString();
    }

}
