<template>
  <div class="home-container">
    <!-- 搜索区域 -->
    <div class="home-search-card">
      <el-row :gutter="16" type="flex" align="middle">
        <el-col :xs="24" :sm="10" :md="8">
          <el-input
            v-model="queryParams.projectName"
            clearable
            placeholder="搜索项目名称"
            prefix-icon="el-icon-search"
            @keyup.enter.native="handleSearch"
          />
        </el-col>
        <el-col :xs="24" :sm="8" :md="6">
          <el-select
            v-model="queryParams.projectStatus"
            clearable
            placeholder="项目状态"
            class="home-status-select"
          >
            <el-option
              v-for="dict in dict.type.project_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-col>
        <el-col :xs="24" :sm="6" :md="4">
          <el-button type="primary" icon="el-icon-search" @click="handleSearch">
            搜索
          </el-button>
        </el-col>
      </el-row>
    </div>

    <el-row :gutter="32" v-if="isStatistics">
      <el-col :span="12">
        <div class="chart-wrapper">
          <PieChart :chart-data="projectStatisticsData" :chart-title="projectStatisticsName"/>
        </div>
      </el-col>
      <el-col :span="12">
        <div class="chart-wrapper">
          <BarAutoCarouselCharts :chart-data="signUpStatisticsData" :chart-name="signUpStatisticsName"/>
        </div>
      </el-col>
    </el-row>
    <p style="margin-top: 20px;text-align: center;font-size: 24px;font-weight: bold">项目信息</p>
    <!-- 项目卡片列表 -->
    <div class="project-list">
      <el-row :gutter="24">
        <el-col
          v-for="item in projectList"
          :key="item.id"
          :xs="24"
          :sm="12"
          :md="8"
          :lg="6"
        >
          <el-card class="project-card" shadow="hover">
            <div class="project-card-ribbon"/>
            <div class="project-card-body">
              <div class="project-card-header">
                <div class="project-title" :title="item.projectName">
                  {{ item.projectName }}
                </div>
                <div class="project-status">
                  <dict-tag
                    v-if="item.projectStatus !== undefined && item.projectStatus !== null"
                    :options="dict.type.project_status"
                    :value="item.projectStatus"
                  />
                </div>
              </div>

              <div class="project-meta">
                <div class="meta-item">
                  <span class="meta-label">名额</span>
                  <span class="meta-value">
                    {{ item.currentNumber || 0 }}/{{ item.quotaLimit || '不限' }}
                  </span>
                </div>
                <div class="meta-item">
                  <span class="meta-label">报名条件</span>
                  <span class="meta-value ellipsis">
                    {{ item.registrationConditions || '无特殊条件' }}
                  </span>
                </div>
                <div class="meta-item">
                  <span class="meta-label">时间</span>
                  <span class="meta-value ellipsis">
                    {{ formatDate(item.startTime) }} - {{ formatDate(item.endTime) }}
                  </span>
                </div>
                <div class="meta-item">
                  <span class="meta-label">创建人</span>
                  <span class="meta-value ellipsis">
                    {{ item.userName || '系统' }}
                  </span>
                </div>
              </div>

              <div class="project-desc ellipsis-2">
                {{ item.remark || '这个项目暂时还没有描述信息。' }}
              </div>

              <div class="project-card-footer">
                <div class="footer-left">
                  <i class="el-icon-time"/>
                  <span class="footer-text">
                    创建于 {{ formatDate(item.createTime) }}
                  </span>
                </div>
                <el-button
                  type="primary"
                  size="mini"
                  round
                  @click="openSignUpDialog(item)"
                >
                  立即报名
                </el-button>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>

      <!-- 空状态 -->
      <el-empty
        v-if="!loading && projectList.length === 0"
        description="暂无项目，稍后再来看看～"
        class="home-empty"
      />

      <!-- 底部加载区域 -->
      <div v-if="projectList.length" class="load-more-wrapper">
        <div v-if="loading" class="load-more-inner">
          <el-spinner class="load-more-spinner"/>
          <span class="load-more-text">正在加载更多项目...</span>
        </div>
        <div v-else-if="finished" class="load-more-inner finished">
          <span class="load-more-text">已经到底啦</span>
        </div>
        <div v-else class="load-more-inner">
          <el-button
            size="mini"
            plain
            @click="loadMore"
          >
            加载更多
          </el-button>
        </div>
      </div>
    </div>

    <!-- 报名对话框（复用报名管理的字段） -->
    <el-dialog
      :title="signUpTitle"
      :visible.sync="signUpOpen"
      width="520px"
      append-to-body
    >
      <el-form
        ref="signUpFormRef"
        :model="signUpForm"
        :rules="signUpRules"
        label-width="90px"
      >
        <el-form-item label="报名原因" prop="reason">
          <el-input
            v-model="signUpForm.reason"
            type="textarea"
            :rows="3"
            placeholder="请简单说明报名原因"
          />
        </el-form-item>
        <el-form-item label="描述" prop="remark">
          <el-input
            v-model="signUpForm.remark"
            type="textarea"
            :rows="2"
            placeholder="可以补充一些说明（可选）"
          />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="closeSignUpDialog">取 消</el-button>
        <el-button
          type="primary"
          :loading="signing"
          @click="submitSignUp"
        >
          确 定
        </el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {listProjectInfo} from "@/api/manage/projectInfo";
import {addSignUpInfo} from "@/api/manage/signUpInfo";
import PieChart from "@/components/Echarts/PieChart.vue";
import BarAutoCarouselCharts from "@/components/Echarts/BarAutoCarouselCharts.vue";
import {projectStatistics, signUpStatistics} from "@/api/manage/statistics";
import {checkPermi} from "@/utils/permission";

export default {
  name: "Index",
  components: {BarAutoCarouselCharts, PieChart},
  dicts: ["project_status", "sign_up_status"],
  data() {
    return {
      isStatistics: false,
      projectStatisticsData: [],
      projectStatisticsName: "项目报名通过率",
      signUpStatisticsData: {},
      signUpStatisticsName: "项目报名统计",
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 8,
        projectName: null,
        projectStatus: null,
      },
      // 项目列表
      projectList: [],
      // 总条数
      total: 0,
      // 加载状态
      loading: false,
      // 是否加载完所有数据
      finished: false,
      // 报名弹窗
      signUpOpen: false,
      signUpTitle: "项目报名",
      signing: false,
      signUpForm: {
        id: null,
        projectId: null,
        projectName: "",
        userId: null,
        reason: "",
        signUpTime: "",
        signUpStatus: null,
        remark: "",
      },
      signUpRules: {
        projectId: [
          {required: true, message: "项目不能为空", trigger: "blur"},
        ],
        userId: [
          {required: true, message: "用户不能为空", trigger: "blur"},
        ],
        reason: [
          {required: true, message: "报名原因不能为空", trigger: "blur"},
        ],
        signUpTime: [
          {required: true, message: "报名时间不能为空", trigger: "change"},
        ],
        signUpStatus: [
          {required: true, message: "报名状态不能为空", trigger: "change"},
        ],
      },
    };
  },
  created() {
    this.isStatistics = checkPermi(["manage:statistics"])
    this.getList(false);
    // 监听滚动做下拉加载
    if (typeof window !== "undefined") {
      window.addEventListener("scroll", this.handleScroll, {passive: true});
    }
    this.getStatisticsData();
  },
  beforeDestroy() {
    if (typeof window !== "undefined") {
      window.removeEventListener("scroll", this.handleScroll);
    }
  },
  methods: {
    getStatisticsData() {
      if (this.isStatistics) {
        this.getProjectStatisticsData()
        this.getSignUpStatisticsData()
      }
    },
    getProjectStatisticsData() {
      projectStatistics(this.queryParams).then(res => {
        this.projectStatisticsData = res.data;
      })
    },
    getSignUpStatisticsData() {
      signUpStatistics(this.queryParams).then(res => {
        this.signUpStatisticsData = res.data;
      })
    },
    /** 时间格式化 */
    formatDate(val) {
      if (!val) return "--";
      // 使用全局 parseTime 或简单截取
      try {
        if (this.parseTime) {
          return this.parseTime(val, "{y}-{m}-{d}");
        }
      } catch (e) {
        // ignore
      }
      const str = String(val);
      return str.length > 10 ? str.substr(0, 10) : str;
    },
    /** 查询项目列表 */
    getList(append = false) {
      if (this.loading) return;
      this.loading = true;
      listProjectInfo(this.queryParams)
        .then((response) => {
          const rows = response.rows || [];
          this.total = response.total || 0;
          if (append) {
            this.projectList = this.projectList.concat(rows);
          } else {
            this.projectList = rows;
          }
          // 判断是否全部加载完成
          if (this.projectList.length >= this.total || rows.length === 0) {
            this.finished = true;
          } else {
            this.finished = false;
          }
        })
        .finally(() => {
          this.loading = false;
        });
    },
    /** 搜索 */
    handleSearch() {
      this.queryParams.pageNum = 1;
      this.finished = false;
      this.getStatisticsData()
      this.getList(false);
    },
    /** 加载更多（点击或滚动触发） */
    loadMore() {
      if (this.loading || this.finished) return;
      this.queryParams.pageNum += 1;
      this.getList(true);
    },
    /** 滚动到底部自动加载更多 */
    handleScroll() {
      if (this.loading || this.finished) return;
      const scrollTop =
        window.pageYOffset ||
        document.documentElement.scrollTop ||
        document.body.scrollTop;
      const clientHeight =
        document.documentElement.clientHeight || document.body.clientHeight;
      const scrollHeight =
        document.documentElement.scrollHeight || document.body.scrollHeight;
      if (scrollTop + clientHeight + 100 >= scrollHeight) {
        this.loadMore();
      }
    },
    /** 打开报名弹窗 */
    openSignUpDialog(row) {
      this.resetSignUpForm();
      this.signUpTitle = `报名 - ${row.projectName || ""}`;
      this.signUpForm.projectId = row.id;
      this.signUpForm.projectName = row.projectName || "";
      // 默认今天
      const today = this.formatDateForPicker(new Date());
      this.signUpForm.signUpTime = today;
      // 默认第一个状态或'0'
      const list = (this.dict && this.dict.type && this.dict.type.sign_up_status) || [];
      this.signUpForm.signUpStatus = list.length ? list[0].value : "0";
      this.signUpOpen = true;
    },
    /** 关闭报名弹窗 */
    closeSignUpDialog() {
      this.signUpOpen = false;
    },
    /** 重置报名表单 */
    resetSignUpForm() {
      this.signUpForm = {
        id: null,
        projectId: null,
        projectName: "",
        userId: null,
        reason: "",
        signUpTime: "",
        signUpStatus: null,
        remark: "",
      };
      if (this.$refs.signUpFormRef) {
        this.$refs.signUpFormRef.resetFields();
      }
    },
    /** 日期转 yyyy-MM-dd 给 date-picker 用 */
    formatDateForPicker(date) {
      try {
        if (this.parseTime) {
          return this.parseTime(date, "{y}-{m}-{d}");
        }
      } catch (e) {
        // ignore
      }
      const d = new Date(date);
      const y = d.getFullYear();
      const m = ("0" + (d.getMonth() + 1)).slice(-2);
      const day = ("0" + d.getDate()).slice(-2);
      return `${y}-${m}-${day}`;
    },
    /** 提交报名 */
    submitSignUp() {
      this.$refs["signUpFormRef"].validate((valid) => {
        if (!valid) return;
        this.signing = true;
        const payload = {
          projectId: this.signUpForm.projectId,
          userId: this.signUpForm.userId,
          reason: this.signUpForm.reason,
          signUpTime: this.signUpForm.signUpTime,
          signUpStatus: this.signUpForm.signUpStatus,
          remark: this.signUpForm.remark,
        };
        addSignUpInfo(payload)
          .then(() => {
            this.$modal.msgSuccess("报名成功");
            this.signUpOpen = false;
            // 报名成功后刷新列表，更新人数等
            this.queryParams.pageNum = 1;
            this.finished = false;
            this.getList(false);
          })
          .finally(() => {
            this.signing = false;
          });
      });
    },
  },
};
</script>

<style lang="scss" scoped>
.home-container {
  min-height: 100%;
  padding: 20px 24px 40px;
  box-sizing: border-box;
  background: linear-gradient(135deg, #f5f7fb 0%, #f0f2f5 40%, #ffffff 100%);
}

.home-search-card {
  background: #ffffff;
  border-radius: 12px;
  padding: 16px 20px;
  box-shadow: 0 6px 18px rgba(31, 45, 61, 0.04);
  margin-bottom: 20px;
}

.home-status-select {
  width: 100%;
}

.chart-wrapper {
  background: #fff;
  padding: 16px 16px 0;
  margin-bottom: 32px;
  height: 400px;
}

.project-list {
  min-height: 200px;
}

.project-card {
  border-radius: 14px;
  overflow: hidden;
  margin-bottom: 24px;
  transition: all 0.25s ease;
  border: 1px solid #f0f0f5;
  background: #ffffff;

  &:hover {
    box-shadow: 0 14px 30px rgba(31, 45, 61, 0.12);
    transform: translateY(-4px);
  }
}

.project-card-ribbon {
  height: 4px;
  background: linear-gradient(90deg, #409eff, #36d1dc);
}

.project-card-body {
  padding-top: 10px;
}

.project-card-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 10px;
}

.project-title {
  font-size: 16px;
  font-weight: 600;
  color: #1f2d3d;
  max-width: 70%;
  white-space: nowrap;
  text-overflow: ellipsis;
  overflow: hidden;
}

.project-status {
  flex-shrink: 0;
}

.project-meta {
  margin-bottom: 10px;
  font-size: 13px;
  color: #606266;
}

.meta-item {
  display: flex;
  margin-bottom: 4px;

  .meta-label {
    width: 64px;
    color: #909399;
  }

  .meta-value {
    flex: 1;
    color: #606266;
  }
}

.project-desc {
  font-size: 13px;
  color: #606266;
  margin: 6px 0 10px;
}

.project-card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 6px;
  padding-top: 8px;
  border-top: 1px dashed #ebeef5;
}

.footer-left {
  display: flex;
  align-items: center;
  color: #909399;
  font-size: 12px;

  i {
    margin-right: 4px;
  }
}

.footer-text {
  white-space: nowrap;
}

.ellipsis {
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.ellipsis-2 {
  display: -webkit-box;
  -webkit-line-clamp: 2;
  line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.load-more-wrapper {
  text-align: center;
  margin: 10px 0 5px;
}

.load-more-inner {
  display: inline-flex;
  align-items: center;
  padding: 6px 16px;
  border-radius: 16px;
  background: rgba(255, 255, 255, 0.9);
  box-shadow: 0 4px 12px rgba(31, 45, 61, 0.08);

  &.finished {
    background: transparent;
    box-shadow: none;
  }
}

.load-more-spinner {
  margin-right: 6px;
}

.load-more-text {
  font-size: 12px;
  color: #909399;
}

.home-empty {
  margin-top: 60px;
}
</style>

