<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="编号" prop="id">
        <el-input
          v-model="queryParams.id"
          placeholder="请输入编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="报工单号" prop="reportNo">
        <el-input
          v-model="queryParams.reportNo"
          placeholder="请输入报工单号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工单编号" prop="workOrderNo">
        <el-input
          v-model="queryParams.workOrderNo"
          placeholder="请输入工单编号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工序名称" prop="processName">
        <el-input
          v-model="queryParams.processName"
          placeholder="请输入工序名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="工位名称" prop="workstationName">
        <el-input
          v-model="queryParams.workstationName"
          placeholder="请输入工位名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="设备名称" prop="equipmentName">
        <el-input
          v-model="queryParams.equipmentName"
          placeholder="请输入设备名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="产品名称" prop="productName">
        <el-input
          v-model="queryParams.productName"
          placeholder="请输入产品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="批次号" prop="batchNo">
        <el-input
          v-model="queryParams.batchNo"
          placeholder="请输入批次号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="序列号" prop="serialNo">
        <el-input
          v-model="queryParams.serialNo"
          placeholder="请输入序列号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="报工状态" prop="reportStatus">
        <el-select v-model="queryParams.reportStatus" placeholder="请选择报工状态" clearable>
          <el-option
            v-for="dict in dict.type.mes_report_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="操作人" prop="operatorName">
        <el-input
          v-model="queryParams.operatorName"
          placeholder="请输入操作人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <!--      <el-form-item label="创建人" prop="userId">-->
      <!--        <el-input-->
      <!--          v-model="queryParams.userId"-->
      <!--          placeholder="请输入创建人"-->
      <!--          clearable-->
      <!--          @keyup.enter.native="handleQuery"-->
      <!--        />-->
      <!--      </el-form-item>-->
      <el-form-item label="创建时间">
        <el-date-picker
          v-model="daterangeCreateTime"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['mes:processScanReport:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['mes:processScanReport:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['mes:processScanReport:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="info"
          plain
          icon="el-icon-upload2"
          size="mini"
          @click="handleImport"
          v-hasPermi="['mes:processScanReport:import']"
        >导入
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['mes:processScanReport:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" :columns="columns"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="processScanReportList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" v-if="columns[0].visible" prop="id"/>
      <el-table-column label="报工单号" :show-overflow-tooltip="true" align="center" v-if="columns[1].visible"
                       prop="reportNo"/>
      <el-table-column label="工单编号" :show-overflow-tooltip="true" align="center" v-if="columns[2].visible"
                       prop="workOrderNo"/>
      <el-table-column label="工序名称" :show-overflow-tooltip="true" align="center" v-if="columns[3].visible"
                       prop="processName"/>
      <el-table-column label="工位名称" :show-overflow-tooltip="true" align="center" v-if="columns[4].visible"
                       prop="workstationName"/>
      <el-table-column label="设备名称" :show-overflow-tooltip="true" align="center" v-if="columns[5].visible"
                       prop="equipmentName"/>
      <el-table-column label="扫码条码" align="center" v-if="columns[6].visible" prop="barcode" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.barcode" :width="50" :height="50"/>
        </template>
      </el-table-column>
      <el-table-column label="产品名称" :show-overflow-tooltip="true" align="center" v-if="columns[7].visible"
                       prop="productName"/>
      <el-table-column label="批次号" :show-overflow-tooltip="true" align="center" v-if="columns[8].visible"
                       prop="batchNo"/>
      <el-table-column label="序列号" :show-overflow-tooltip="true" align="center" v-if="columns[9].visible"
                       prop="serialNo"/>
      <el-table-column label="报工数量" :show-overflow-tooltip="true" align="center" v-if="columns[10].visible"
                       prop="reportQty"/>
      <el-table-column label="合格数量" :show-overflow-tooltip="true" align="center" v-if="columns[11].visible"
                       prop="qualifiedQty"/>
      <el-table-column label="不合格数量" :show-overflow-tooltip="true" align="center" v-if="columns[12].visible"
                       prop="unqualifiedQty"/>
      <el-table-column label="报工状态" align="center" v-if="columns[13].visible" prop="reportStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.mes_report_status" :value="scope.row.reportStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="报工时间" align="center" v-if="columns[14].visible" prop="reportTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.reportTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作人" :show-overflow-tooltip="true" align="center" v-if="columns[15].visible"
                       prop="operatorName"/>
      <el-table-column label="备注" :show-overflow-tooltip="true" align="center" v-if="columns[16].visible"
                       prop="remark"/>
      <el-table-column label="创建人" :show-overflow-tooltip="true" align="center" v-if="columns[17].visible"
                       prop="userName"/>
      <el-table-column label="创建时间" align="center" v-if="columns[18].visible" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="更新时间" align="center" v-if="columns[19].visible" prop="updateTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['mes:processScanReport:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['mes:processScanReport:remove']"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改工序扫码报工对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="10">
          <el-col :span="12">
            <el-form-item label="报工单号" prop="reportNo">
              <el-input v-model="form.reportNo" placeholder="请输入报工单号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工单编号" prop="workOrderNo">
              <el-input v-model="form.workOrderNo" placeholder="请输入工单编号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工序名称" prop="processName">
              <el-input v-model="form.processName" placeholder="请输入工序名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工位名称" prop="workstationName">
              <el-input v-model="form.workstationName" placeholder="请输入工位名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="设备名称" prop="equipmentName">
              <el-input v-model="form.equipmentName" placeholder="请输入设备名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="产品名称" prop="productName">
              <el-input v-model="form.productName" placeholder="请输入产品名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批次号" prop="batchNo">
              <el-input v-model="form.batchNo" placeholder="请输入批次号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="序列号" prop="serialNo">
              <el-input v-model="form.serialNo" placeholder="请输入序列号"/>
            </el-form-item>
          </el-col>
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="报工数量" prop="reportQty">-->
          <!--              <el-input-number :min="0" style="width: 100%" v-model="form.reportQty" placeholder="请输入报工数量" @change="calcUnqualified"/>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="合格数量" prop="qualifiedQty">-->
          <!--              <el-input-number :min="0" :max="form.reportQty || 0" style="width: 100%" v-model="form.qualifiedQty" placeholder="请输入合格数量" @change="calcUnqualified"/>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <!--          <el-col :span="12">-->
          <!--            <el-form-item label="不合格数" prop="unqualifiedQty">-->
          <!--              <el-input :readonly="true" v-model="form.unqualifiedQty" placeholder="自动计算"/>-->
          <!--            </el-form-item>-->
          <!--          </el-col>-->
          <el-col :span="12">
            <el-form-item label="报工状态" prop="reportStatus">
              <el-radio-group v-model="form.reportStatus">
                <el-radio
                  v-for="dict in dict.type.mes_report_status"
                  :key="dict.value"
                  :label="dict.value"
                >{{ dict.label }}
                </el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="报工时间" prop="reportTime">
              <el-date-picker clearable
                              v-model="form.reportTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择报工时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="操作人" prop="operatorName">
              <el-input v-model="form.operatorName" placeholder="请输入操作人"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="扫码条码" prop="barcode">
              <image-upload v-model="form.barcode"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 工序扫码报工导入对话框 -->
    <el-dialog :title="upload.title" :visible.sync="upload.open" width="400px" append-to-body>
      <el-upload ref="upload" :limit="1" accept=".xlsx, .xls" :headers="upload.headers"
                 :action="upload.url " :disabled="upload.isUploading"
                 :on-progress="handleFileUploadProgress" :on-success="handleFileSuccess" :auto-upload="false" drag>
        <i class="el-icon-upload"></i>
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <div class="el-upload__tip text-center" slot="tip">
          <span>仅允许导入xls、xlsx格式文件。</span>
          <el-link type="primary" :underline="false" style="font-size: 12px; vertical-align: baseline"
                   @click="importTemplate">下载模板
          </el-link>
        </div>
      </el-upload>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitFileForm">确 定</el-button>
        <el-button @click="upload.open = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listProcessScanReport,
  getProcessScanReport,
  delProcessScanReport,
  addProcessScanReport,
  updateProcessScanReport,
  importProcessScanReport,
  importTemplateProcessScanReport
} from "@/api/mes/processScanReport";
import {getToken} from "@/utils/auth";

export default {
  name: "ProcessScanReport",
  dicts: ['mes_report_status'],
  data() {
    return {
      //表格展示列
      columns: [
        {key: 0, label: '编号', visible: true},
        {key: 1, label: '报工单号', visible: true},
        {key: 2, label: '工单编号', visible: true},
        {key: 3, label: '工序名称', visible: true},
        {key: 4, label: '工位名称', visible: true},
        {key: 5, label: '设备名称', visible: true},
        {key: 6, label: '扫码条码', visible: true},
        {key: 7, label: '产品名称', visible: true},
        {key: 8, label: '批次号', visible: true},
        {key: 9, label: '序列号', visible: true},
        {key: 10, label: '报工数量', visible: true},
        {key: 11, label: '合格数量', visible: true},
        {key: 12, label: '不合格数量', visible: true},
        {key: 13, label: '报工状态', visible: true},
        {key: 14, label: '报工时间', visible: true},
        {key: 15, label: '操作人', visible: true},
        {key: 16, label: '备注', visible: false},
        {key: 17, label: '创建人', visible: true},
        {key: 18, label: '创建时间', visible: true},
        {key: 19, label: '更新时间', visible: false},
      ],
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 工序扫码报工表格数据
      processScanReportList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 更新时间时间范围
      daterangeCreateTime: [],
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        id: null,
        reportNo: null,
        workOrderNo: null,
        processName: null,
        workstationName: null,
        equipmentName: null,
        productName: null,
        batchNo: null,
        serialNo: null,
        reportStatus: null,
        operatorName: null,
        userId: null,
        createTime: null,
      },
      // 表单参数
      form: {},
      // 导出地址
      exportUrl: 'mes/processScanReport/export',
      // 工序扫码报工导入参数
      upload: {
        // 是否显示弹出层（工序扫码报工导入）
        open: false,
        // 弹出层标题（工序扫码报工导入）
        title: "",
        // 是否禁用上传
        isUploading: false,
        // 是否更新已经存在的工序扫码报工数据
        updateSupport: 0,
        // 设置上传的请求头部
        headers: {Authorization: "Bearer " + getToken()},
        // 上传的地址
        url: process.env.VUE_APP_BASE_API + "/mes/processScanReport/importData",
        // 下载模板的地址
        templateUrl: 'mes/processScanReport/importTemplate'
      },
      // 表单校验
      rules: {
        reportNo: [
          {required: true, message: "报工单号不能为空", trigger: "blur"}
        ],
        workOrderNo: [
          {required: true, message: "工单编号不能为空", trigger: "blur"}
        ],
        processName: [
          {required: true, message: "工序名称不能为空", trigger: "blur"}
        ],
        barcode: [
          {required: false, message: "扫码条码不能为空", trigger: "blur"}
        ],
        reportQty: [
          {required: true, message: "报工数量不能为空", trigger: "blur"}
        ],
        qualifiedQty: [
          {required: true, message: "合格数量不能为空", trigger: "blur"}
        ],
        unqualifiedQty: [
          {required: true, message: "不合格数量不能为空", trigger: "blur"}
        ],
        reportStatus: [
          {required: true, message: "报工状态不能为空", trigger: "change"}
        ],
        reportTime: [
          {required: true, message: "报工时间不能为空", trigger: "blur"}
        ],
        userId: [
          {required: true, message: "创建人不能为空", trigger: "blur"}
        ],
        createTime: [
          {required: true, message: "创建时间不能为空", trigger: "blur"}
        ],
        updateTime: [
          {required: true, message: "更新时间不能为空", trigger: "blur"}
        ]
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询工序扫码报工列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeCreateTime && '' != this.daterangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.daterangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.daterangeCreateTime[1];
      }
      listProcessScanReport(this.queryParams).then(response => {
        this.processScanReportList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        reportNo: null,
        workOrderNo: null,
        processName: null,
        workstationName: null,
        equipmentName: null,
        barcode: null,
        productName: null,
        batchNo: null,
        serialNo: null,
        reportQty: null,
        qualifiedQty: null,
        unqualifiedQty: null,
        reportStatus: null,
        reportTime: null,
        operatorName: null,
        remark: null,
        userId: null,
        createTime: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.daterangeCreateTime = [];
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加工序扫码报工";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProcessScanReport(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改工序扫码报工";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProcessScanReport(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProcessScanReport(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除工序扫码报工编号为"' + ids + '"的数据项？').then(function () {
        return delProcessScanReport(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(this.exportUrl, {
        ...this.queryParams
      }, `processScanReport_${new Date().getTime()}.xlsx`)
    },
    /** 导入按钮操作 */
    handleImport() {
      this.upload.title = "工序扫码报工导入";
      this.upload.open = true;
    },
    /** 下载模板操作 */
    importTemplate() {
      this.download(this.upload.templateUrl, {}, `processScanReport_template_${new Date().getTime()}.xlsx`)
    },
    // 文件上传中处理
    handleFileUploadProgress(event, file, fileList) {
      this.upload.isUploading = true;
    },
    // 文件上传成功处理
    handleFileSuccess(response, file, fileList) {
      this.upload.open = false;
      this.upload.isUploading = false;
      this.$refs.upload.clearFiles();
      this.$alert("<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" + response.msg + "</div>", "导入结果", {dangerouslyUseHTMLString: true});
      this.getList();
    },
    // 提交上传文件
    submitFileForm() {
      this.$refs.upload.submit();
    },
    /** 自动计算不合格数量 */
    calcUnqualified() {
      const reportQty = this.form.reportQty || 0;
      const qualifiedQty = this.form.qualifiedQty || 0;
      this.form.unqualifiedQty = Math.max(0, reportQty - qualifiedQty);
    }
  }
};
</script>
