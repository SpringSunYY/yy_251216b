package com.lz.manage.controller;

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
import com.lz.manage.model.domain.ProjectInfo;
import com.lz.manage.model.vo.projectInfo.ProjectInfoVo;
import com.lz.manage.model.dto.projectInfo.ProjectInfoQuery;
import com.lz.manage.model.dto.projectInfo.ProjectInfoInsert;
import com.lz.manage.model.dto.projectInfo.ProjectInfoEdit;
import com.lz.manage.service.IProjectInfoService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 项目信息Controller
 *
 * @author YY
 * @date 2025-12-18
 */
@RestController
@RequestMapping("/manage/projectInfo")
public class ProjectInfoController extends BaseController
{
    @Resource
    private IProjectInfoService projectInfoService;

    /**
     * 查询项目信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:projectInfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(ProjectInfoQuery projectInfoQuery)
    {
        ProjectInfo projectInfo = ProjectInfoQuery.queryToObj(projectInfoQuery);
        startPage();
        List<ProjectInfo> list = projectInfoService.selectProjectInfoList(projectInfo);
        List<ProjectInfoVo> listVo= list.stream().map(ProjectInfoVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出项目信息列表
     */
    @PreAuthorize("@ss.hasPermi('manage:projectInfo:export')")
    @Log(title = "项目信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ProjectInfoQuery projectInfoQuery)
    {
        ProjectInfo projectInfo = ProjectInfoQuery.queryToObj(projectInfoQuery);
        List<ProjectInfo> list = projectInfoService.selectProjectInfoList(projectInfo);
        ExcelUtil<ProjectInfo> util = new ExcelUtil<ProjectInfo>(ProjectInfo.class);
        util.exportExcel(response, list, "项目信息数据");
    }

    /**
     * 获取项目信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:projectInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        ProjectInfo projectInfo = projectInfoService.selectProjectInfoById(id);
        return success(ProjectInfoVo.objToVo(projectInfo));
    }

    /**
     * 新增项目信息
     */
    @PreAuthorize("@ss.hasPermi('manage:projectInfo:add')")
    @Log(title = "项目信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ProjectInfoInsert projectInfoInsert)
    {
        ProjectInfo projectInfo = ProjectInfoInsert.insertToObj(projectInfoInsert);
        return toAjax(projectInfoService.insertProjectInfo(projectInfo));
    }

    /**
     * 修改项目信息
     */
    @PreAuthorize("@ss.hasPermi('manage:projectInfo:edit')")
    @Log(title = "项目信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ProjectInfoEdit projectInfoEdit)
    {
        ProjectInfo projectInfo = ProjectInfoEdit.editToObj(projectInfoEdit);
        return toAjax(projectInfoService.updateProjectInfo(projectInfo));
    }

    /**
     * 删除项目信息
     */
    @PreAuthorize("@ss.hasPermi('manage:projectInfo:remove')")
    @Log(title = "项目信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(projectInfoService.deleteProjectInfoByIds(ids));
    }

    /**
     * 导入项目信息数据
     */
    @PreAuthorize("@ss.hasPermi('manage:projectInfo:import')")
    @Log(title = "项目信息", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<ProjectInfo> util = new ExcelUtil<ProjectInfo>(ProjectInfo.class);
        List<ProjectInfo> projectInfoList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = projectInfoService.importProjectInfoData(projectInfoList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载项目信息导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<ProjectInfo> util = new ExcelUtil<ProjectInfo>(ProjectInfo.class);
        util.importTemplateExcel(response, "项目信息数据");
    }
}
