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
import com.lz.manage.model.domain.SignUpInfo;
import com.lz.manage.model.vo.signUpInfo.SignUpInfoVo;
import com.lz.manage.model.dto.signUpInfo.SignUpInfoQuery;
import com.lz.manage.model.dto.signUpInfo.SignUpInfoInsert;
import com.lz.manage.model.dto.signUpInfo.SignUpInfoEdit;
import com.lz.manage.service.ISignUpInfoService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 报名Controller
 *
 * @author YY
 * @date 2025-12-18
 */
@RestController
@RequestMapping("/manage/signUpInfo")
public class SignUpInfoController extends BaseController
{
    @Resource
    private ISignUpInfoService signUpInfoService;

    /**
     * 查询报名列表
     */
    @PreAuthorize("@ss.hasPermi('manage:signUpInfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(SignUpInfoQuery signUpInfoQuery)
    {
        SignUpInfo signUpInfo = SignUpInfoQuery.queryToObj(signUpInfoQuery);
        startPage();
        List<SignUpInfo> list = signUpInfoService.selectSignUpInfoList(signUpInfo);
        List<SignUpInfoVo> listVo= list.stream().map(SignUpInfoVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出报名列表
     */
    @PreAuthorize("@ss.hasPermi('manage:signUpInfo:export')")
    @Log(title = "报名", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SignUpInfoQuery signUpInfoQuery)
    {
        SignUpInfo signUpInfo = SignUpInfoQuery.queryToObj(signUpInfoQuery);
        List<SignUpInfo> list = signUpInfoService.selectSignUpInfoList(signUpInfo);
        ExcelUtil<SignUpInfo> util = new ExcelUtil<SignUpInfo>(SignUpInfo.class);
        util.exportExcel(response, list, "报名数据");
    }

    /**
     * 获取报名详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:signUpInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        SignUpInfo signUpInfo = signUpInfoService.selectSignUpInfoById(id);
        return success(SignUpInfoVo.objToVo(signUpInfo));
    }

    /**
     * 新增报名
     */
    @PreAuthorize("@ss.hasPermi('manage:signUpInfo:add')")
    @Log(title = "报名", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SignUpInfoInsert signUpInfoInsert)
    {
        SignUpInfo signUpInfo = SignUpInfoInsert.insertToObj(signUpInfoInsert);
        return toAjax(signUpInfoService.insertSignUpInfo(signUpInfo));
    }

    /**
     * 修改报名
     */
    @PreAuthorize("@ss.hasPermi('manage:signUpInfo:edit')")
    @Log(title = "报名", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SignUpInfoEdit signUpInfoEdit)
    {
        SignUpInfo signUpInfo = SignUpInfoEdit.editToObj(signUpInfoEdit);
        return toAjax(signUpInfoService.updateSignUpInfo(signUpInfo));
    }

    /**
     * 审核报名
     */
    @PreAuthorize("@ss.hasPermi('manage:signUpInfo:audit')")
    @Log(title = "报名", businessType = BusinessType.UPDATE)
    @PutMapping("/audit")
    public AjaxResult audit(@RequestBody SignUpInfoEdit signUpInfoEdit){
        SignUpInfo signUpInfo = SignUpInfoEdit.editToObj(signUpInfoEdit);
        return toAjax(signUpInfoService.auditSignUpInfo(signUpInfo));
    }

    /**
     * 删除报名
     */
    @PreAuthorize("@ss.hasPermi('manage:signUpInfo:remove')")
    @Log(title = "报名", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(signUpInfoService.deleteSignUpInfoByIds(ids));
    }

    /**
     * 导入报名数据
     */
    @PreAuthorize("@ss.hasPermi('manage:signUpInfo:import')")
    @Log(title = "报名", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(MultipartFile file, boolean updateSupport) throws Exception
    {
        ExcelUtil<SignUpInfo> util = new ExcelUtil<SignUpInfo>(SignUpInfo.class);
        List<SignUpInfo> signUpInfoList = util.importExcel(file.getInputStream());
        String operName = getUsername();
        String message = signUpInfoService.importSignUpInfoData(signUpInfoList, updateSupport, operName);
        return success(message);
    }

    /**
     * 下载报名导入模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<SignUpInfo> util = new ExcelUtil<SignUpInfo>(SignUpInfo.class);
        util.importTemplateExcel(response, "报名数据");
    }
}
