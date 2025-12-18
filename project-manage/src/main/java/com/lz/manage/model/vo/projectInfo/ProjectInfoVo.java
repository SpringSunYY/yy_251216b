package com.lz.manage.model.vo.projectInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.manage.model.domain.ProjectInfo;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 项目信息Vo对象 tb_project_info
 *
 * @author YY
 * @date 2025-12-18
 */
@Data
public class ProjectInfoVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 项目编号
     */
    private Long id;

    /**
     * 项目名称
     */
    private String projectName;

    /**
     * 名额限制
     */
    private Long quotaLimit;

    /**
     * 报名人数
     */
    private Long currentNumber;

    /**
     * 报名条件
     */
    private String registrationConditions;

    /**
     * 项目状态
     */
    private String projectStatus;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date endTime;

    /**
     * 创建人
     */
    private Long userId;
    private String userName;


    /**
     * 描述
     */
    private String remark;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateTime;


    /**
     * 对象转封装类
     *
     * @param projectInfo ProjectInfo实体对象
     * @return ProjectInfoVo
     */
    public static ProjectInfoVo objToVo(ProjectInfo projectInfo) {
        if (projectInfo == null) {
            return null;
        }
        ProjectInfoVo projectInfoVo = new ProjectInfoVo();
        BeanUtils.copyProperties(projectInfo, projectInfoVo);
        return projectInfoVo;
    }
}
