package com.lz.mes.controller;

import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.lz.common.annotation.Log;
import com.lz.common.core.controller.BaseController;
import com.lz.common.core.domain.AjaxResult;
import com.lz.common.enums.BusinessType;
import com.lz.mes.model.domain.ProcessScanReport;
import com.lz.mes.model.vo.processScanReport.ProcessScanReportVo;
import com.lz.mes.model.dto.processScanReport.ProcessScanReportQuery;
import com.lz.mes.model.dto.processScanReport.ProcessScanReportInsert;
import com.lz.mes.model.dto.processScanReport.ProcessScanReportEdit;
import com.lz.mes.service.IProcessScanReportService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 工序扫码报工Controller
 *
 * @author YY
 * @date 2026-05-11
 */
@RestController
@RequestMapping("/mes/processScanReport")
public class ProcessScanReportController extends BaseController
{
    @Resource
    private IProcessScanReportService processScanReportService;

    /**
     * 查询工序扫码报工列表
     */
    @PreAuthorize("@ss.hasPermi('mes:processScanReport:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProcessScanReportQuery processScanReportQuery)
    {
        ProcessScanReport processScanReport = ProcessScanReportQuery.queryToObj(processScanReportQuery);
        startPage();
        List<ProcessScanReport> list = processScanReportService.selectProcessScanReportList(processScanReport);
        List<ProcessScanReportVo> listVo= list.stream().map(ProcessScanReportVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出工序扫码报工列表
     */
    @PreAuthorize("@ss.hasPermi('mes:processScanReport:export')")
    @Log(title = "工序扫码报工", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProcessScanReportQuery processScanReportQuery)
    {
        ProcessScanReport processScanReport = ProcessScanReportQuery.queryToObj(processScanReportQuery);
        List<ProcessScanReport> list = processScanReportService.selectProcessScanReportList(processScanReport);
        ExcelUtil<ProcessScanReport> util = new ExcelUtil<ProcessScanReport>(ProcessScanReport.class);
        util.exportExcel(response, list, "工序扫码报工数据");
    }

    /**
     * 获取工序扫码报工详细信息
     */
    @PreAuthorize("@ss.hasPermi('mes:processScanReport:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        ProcessScanReport processScanReport = processScanReportService.selectProcessScanReportById(id);
        return success(ProcessScanReportVo.objToVo(processScanReport));
    }

    /**
     * 新增工序扫码报工
     */
    @PreAuthorize("@ss.hasPermi('mes:processScanReport:add')")
    @Log(title = "工序扫码报工", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProcessScanReportInsert processScanReportInsert)
    {
        ProcessScanReport processScanReport = ProcessScanReportInsert.insertToObj(processScanReportInsert);
        return toAjax(processScanReportService.insertProcessScanReport(processScanReport));
    }

    /**
     * 修改工序扫码报工
     */
    @PreAuthorize("@ss.hasPermi('mes:processScanReport:edit')")
    @Log(title = "工序扫码报工", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProcessScanReportEdit processScanReportEdit)
    {
        ProcessScanReport processScanReport = ProcessScanReportEdit.editToObj(processScanReportEdit);
        return toAjax(processScanReportService.updateProcessScanReport(processScanReport));
    }

    /**
     * 删除工序扫码报工
     */
    @PreAuthorize("@ss.hasPermi('mes:processScanReport:remove')")
    @Log(title = "工序扫码报工", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(processScanReportService.deleteProcessScanReportByIds(ids));
    }

    /**
     * 导入工序扫码报工数据
     */
    @PreAuthorize("@ss.hasPermi('mes:processScanReport:import')")
    @Log(title = "工序扫码报工", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file) throws Exception
    {
        ExcelUtil<ProcessScanReport> util = new ExcelUtil<ProcessScanReport>(ProcessScanReport.class);
        List<ProcessScanReport> processScanReportList = util.importExcel(file.getInputStream());
        Long operUserId = getUserId();
        String operUserName = getUsername();
        String message = processScanReportService.importProcessScanReportData(processScanReportList, operUserId, operUserName);
        return success(message);
    }

    /**
     * 下载工序扫码报工导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<ProcessScanReport> util = new ExcelUtil<ProcessScanReport>(ProcessScanReport.class);
        util.importTemplateExcel(response, "工序扫码报工数据");
    }
}
