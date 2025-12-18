package com.lz.manage.model.dto.projectInfo;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.manage.model.domain.ProjectInfo;
/**
 * 项目信息Vo对象 tb_project_info
 *
 * @author YY
 * @date 2025-12-18
 */
@Data
public class ProjectInfoInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 项目名称 */
    private String projectName;

    /** 名额限制 */
    private Long quotaLimit;

    /** 报名人数 */
    private Long currentNumber;

    /** 报名条件 */
    private String registrationConditions;

    /** 项目状态 */
    private String projectStatus;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;

    /** 创建人 */
    private Long userId;

    /** 描述 */
    private String remark;

    /**
     * 对象转封装类
     *
     * @param projectInfoInsert 插入对象
     * @return ProjectInfoInsert
     */
    public static ProjectInfo insertToObj(ProjectInfoInsert projectInfoInsert) {
        if (projectInfoInsert == null) {
            return null;
        }
        ProjectInfo projectInfo = new ProjectInfo();
        BeanUtils.copyProperties(projectInfoInsert, projectInfo);
        return projectInfo;
    }
}
