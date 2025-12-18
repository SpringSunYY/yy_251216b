package com.lz.manage.model.dto.projectInfo;

import java.util.Map;
import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.manage.model.domain.ProjectInfo;
/**
 * 项目信息Query对象 tb_project_info
 *
 * @author YY
 * @date 2025-12-18
 */
@Data
public class ProjectInfoQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 项目编号 */
    private Long id;

    /** 项目名称 */
    private String projectName;

    /** 项目状态 */
    private String projectStatus;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param projectInfoQuery 查询对象
     * @return ProjectInfo
     */
    public static ProjectInfo queryToObj(ProjectInfoQuery projectInfoQuery) {
        if (projectInfoQuery == null) {
            return null;
        }
        ProjectInfo projectInfo = new ProjectInfo();
        BeanUtils.copyProperties(projectInfoQuery, projectInfo);
        return projectInfo;
    }
}
