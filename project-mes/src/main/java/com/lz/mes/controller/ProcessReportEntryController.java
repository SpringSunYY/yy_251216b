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
import com.lz.mes.model.domain.ProcessReportEntry;
import com.lz.mes.model.vo.processReportEntry.ProcessReportEntryVo;
import com.lz.mes.model.dto.processReportEntry.ProcessReportEntryQuery;
import com.lz.mes.model.dto.processReportEntry.ProcessReportEntryInsert;
import com.lz.mes.model.dto.processReportEntry.ProcessReportEntryEdit;
import com.lz.mes.service.IProcessReportEntryService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 工序报工数据录入Controller
 *
 * @author YY
 * @date 2026-05-11
 */
@RestController
@RequestMapping("/mes/processReportEntry")
public class ProcessReportEntryController extends BaseController
{
    @Resource
    private IProcessReportEntryService processReportEntryService;

    /**
     * 查询工序报工数据录入列表
     */
    @PreAuthorize("@ss.hasPermi('mes:processReportEntry:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProcessReportEntryQuery processReportEntryQuery)
    {
        ProcessReportEntry processReportEntry = ProcessReportEntryQuery.queryToObj(processReportEntryQuery);
        startPage();
        List<ProcessReportEntry> list = processReportEntryService.selectProcessReportEntryList(processReportEntry);
        List<ProcessReportEntryVo> listVo= list.stream().map(ProcessReportEntryVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出工序报工数据录入列表
     */
    @PreAuthorize("@ss.hasPermi('mes:processReportEntry:export')")
    @Log(title = "工序报工数据录入", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProcessReportEntryQuery processReportEntryQuery)
    {
        ProcessReportEntry processReportEntry = ProcessReportEntryQuery.queryToObj(processReportEntryQuery);
        List<ProcessReportEntry> list = processReportEntryService.selectProcessReportEntryList(processReportEntry);
        ExcelUtil<ProcessReportEntry> util = new ExcelUtil<ProcessReportEntry>(ProcessReportEntry.class);
        util.exportExcel(response, list, "工序报工数据录入数据");
    }

    /**
     * 获取工序报工数据录入详细信息
     */
    @PreAuthorize("@ss.hasPermi('mes:processReportEntry:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        ProcessReportEntry processReportEntry = processReportEntryService.selectProcessReportEntryById(id);
        return success(ProcessReportEntryVo.objToVo(processReportEntry));
    }

    /**
     * 新增工序报工数据录入
     */
    @PreAuthorize("@ss.hasPermi('mes:processReportEntry:add')")
    @Log(title = "工序报工数据录入", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProcessReportEntryInsert processReportEntryInsert)
    {
        ProcessReportEntry processReportEntry = ProcessReportEntryInsert.insertToObj(processReportEntryInsert);
        return toAjax(processReportEntryService.insertProcessReportEntry(processReportEntry));
    }

    /**
     * 修改工序报工数据录入
     */
    @PreAuthorize("@ss.hasPermi('mes:processReportEntry:edit')")
    @Log(title = "工序报工数据录入", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProcessReportEntryEdit processReportEntryEdit)
    {
        ProcessReportEntry processReportEntry = ProcessReportEntryEdit.editToObj(processReportEntryEdit);
        return toAjax(processReportEntryService.updateProcessReportEntry(processReportEntry));
    }

    /**
     * 删除工序报工数据录入
     */
    @PreAuthorize("@ss.hasPermi('mes:processReportEntry:remove')")
    @Log(title = "工序报工数据录入", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(processReportEntryService.deleteProcessReportEntryByIds(ids));
    }

    /**
     * 导入工序报工数据录入数据
     */
    @PreAuthorize("@ss.hasPermi('mes:processReportEntry:import')")
    @Log(title = "工序报工数据录入", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<ProcessReportEntry> util = new ExcelUtil<ProcessReportEntry>(ProcessReportEntry.class);
        List<ProcessReportEntry> processReportEntryList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = processReportEntryService.importProcessReportEntryData(processReportEntryList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载工序报工数据录入导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<ProcessReportEntry> util = new ExcelUtil<ProcessReportEntry>(ProcessReportEntry.class);
        util.importTemplateExcel(response, "工序报工数据录入数据");
    }
}
