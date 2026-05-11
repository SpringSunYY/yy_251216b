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
      <el-form-item label="报工编号" prop="reportNo">
        <el-select
          style="width: 100%"
          v-model="queryParams.reportNo"
          filterable
          remote
          reserve-keyword
          placeholder="请输入报工编号"
          :remote-method="remoteGetReportList"
          :loading="reportLoading">
          <el-option
            v-for="item in reportList"
            :key="item.id"
            :label="item.reportNo"
            :value="item.reportNo">
          </el-option>
        </el-select>
      </el-form-item>
<!--      <el-form-item label="工单编号" prop="workOrderNo">-->
<!--        <el-input-->
<!--          v-model="queryParams.workOrderNo"-->
<!--          placeholder="请输入工单编号"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
<!--      <el-form-item label="工序名称" prop="processName">-->
<!--        <el-input-->
<!--          v-model="queryParams.processName"-->
<!--          placeholder="请输入工序名称"-->
<!--          clearable-->
<!--          @keyup.enter.native="handleQuery"-->
<!--        />-->
<!--      </el-form-item>-->
      <el-form-item label="物料名称" prop="materialName">
        <el-input
          v-model="queryParams.materialName"
          placeholder="请输入物料名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="规格型号" prop="specification">
        <el-input
          v-model="queryParams.specification"
          placeholder="请输入规格型号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="员工姓名" prop="employeeName">
        <el-input
          v-model="queryParams.employeeName"
          placeholder="请输入员工姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="班次" prop="shiftName">
        <el-input
          v-model="queryParams.shiftName"
          placeholder="请输入班次"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="质检结果" prop="qcResult">
        <el-select v-model="queryParams.qcResult" placeholder="请选择质检结果" clearable>
          <el-option
            v-for="dict in dict.type.mes_qc_result"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="质检状态" prop="qcStatus">
        <el-select v-model="queryParams.qcStatus" placeholder="请选择质检状态" clearable>
          <el-option
            v-for="dict in dict.type.mes_qc_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="创建人" prop="userId">
        <el-input
          v-model="queryParams.userId"
          placeholder="请输入创建人"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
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
          v-hasPermi="['mes:processReportEntry:add']"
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
          v-hasPermi="['mes:processReportEntry:edit']"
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
          v-hasPermi="['mes:processReportEntry:remove']"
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
          v-hasPermi="['mes:processReportEntry:import']"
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
          v-hasPermi="['mes:processReportEntry:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" :columns="columns"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="processReportEntryList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" v-if="columns[0].visible" prop="id"/>
      <el-table-column label="报工编号" :show-overflow-tooltip="true" align="center" v-if="columns[1].visible"
                       prop="reportNo"/>
      <el-table-column label="工单编号" :show-overflow-tooltip="true" align="center" v-if="columns[2].visible"
                       prop="workOrderNo"/>
      <el-table-column label="工序名称" :show-overflow-tooltip="true" align="center" v-if="columns[3].visible"
                       prop="processName"/>
      <el-table-column label="物料名称" :show-overflow-tooltip="true" align="center" v-if="columns[4].visible"
                       prop="materialName"/>
      <el-table-column label="规格型号" :show-overflow-tooltip="true" align="center" v-if="columns[5].visible"
                       prop="specification"/>
      <el-table-column label="单位" :show-overflow-tooltip="true" align="center" v-if="columns[6].visible" prop="unit"/>
      <el-table-column label="计划数量" :show-overflow-tooltip="true" align="center" v-if="columns[7].visible"
                       prop="plannedQty"/>
      <el-table-column label="完成数量" :show-overflow-tooltip="true" align="center" v-if="columns[8].visible"
                       prop="completedQty"/>
      <el-table-column label="不良数量" :show-overflow-tooltip="true" align="center" v-if="columns[9].visible"
                       prop="defectQty"/>
      <el-table-column label="不良原因" :show-overflow-tooltip="true" align="center" v-if="columns[10].visible"
                       prop="defectReason"/>
      <el-table-column label="开始时间" align="center" v-if="columns[11].visible" prop="startTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.startTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="结束时间" align="center" v-if="columns[12].visible" prop="endTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.endTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="工时" :show-overflow-tooltip="true" align="center" v-if="columns[13].visible"
                       prop="durationMinutes"/>
      <el-table-column label="员工姓名" :show-overflow-tooltip="true" align="center" v-if="columns[14].visible"
                       prop="employeeName"/>
      <el-table-column label="班次" :show-overflow-tooltip="true" align="center" v-if="columns[15].visible"
                       prop="shiftName"/>
      <el-table-column label="质检结果" align="center" v-if="columns[16].visible" prop="qcResult">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.mes_qc_result" :value="scope.row.qcResult"/>
        </template>
      </el-table-column>
      <el-table-column label="质检状态" align="center" v-if="columns[17].visible" prop="qcStatus">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.mes_qc_status" :value="scope.row.qcStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" :show-overflow-tooltip="true" align="center" v-if="columns[18].visible"
                       prop="remark"/>
      <el-table-column label="创建人" :show-overflow-tooltip="true" align="center" v-if="columns[19].visible"
                       prop="userName"/>
      <el-table-column label="创建时间" align="center" v-if="columns[20].visible" prop="createTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="更新时间" align="center" v-if="columns[21].visible" prop="updateTime" width="180">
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
            v-hasPermi="['mes:processReportEntry:edit']"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['mes:processReportEntry:remove']"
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

    <!-- 添加或修改工序报工数据录入对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="800px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="报工编号" prop="reportNo">
              <el-select
                style="width: 100%"
                v-model="form.reportNo"
                filterable
                remote
                reserve-keyword
                placeholder="请输入报工编号"
                :remote-method="remoteGetReportList"
                :loading="reportLoading">
                <el-option
                  v-for="item in reportList"
                  :key="item.id"
                  :label="item.reportNo"
                  :value="item.reportNo">
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="物料名称" prop="materialName">
              <el-input v-model="form.materialName" placeholder="请输入物料名称"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="规格型号" prop="specification">
              <el-input v-model="form.specification" placeholder="请输入规格型号"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="单位" prop="unit">
              <el-input v-model="form.unit" placeholder="请输入单位"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="计划数量" prop="plannedQty">
              <el-input-number :min="0" style="width: 100%" v-model="form.plannedQty" placeholder="请输入计划数量"
                               @change="calcDefect"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="完成数量" prop="completedQty">
              <el-input-number :min="0" :max="form.plannedQty || 0" style="width: 100%" v-model="form.completedQty"
                               placeholder="请输入完成数量" @change="calcDefect"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="不良数量" prop="defectQty">
              <el-input :readonly="true" v-model="form.defectQty" placeholder="自动计算"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="不良原因" prop="defectReason">
              <el-input v-model="form.defectReason" placeholder="请输入不良原因"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="开始时间" prop="startTime">
              <el-date-picker clearable
                              v-model="form.startTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择开始时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束时间" prop="endTime">
              <el-date-picker clearable
                              v-model="form.endTime"
                              type="date"
                              value-format="yyyy-MM-dd"
                              placeholder="请选择结束时间">
              </el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="工时" prop="durationMinutes">
              <el-input-number :min="0" style="width: 100%" v-model="form.durationMinutes"
                               placeholder="请输入工时（分钟）"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="员工姓名" prop="employeeName">
              <el-input v-model="form.employeeName" placeholder="请输入员工姓名"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="班次" prop="shiftName">
              <el-input v-model="form.shiftName" placeholder="请输入班次"/>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="质检结果" prop="qcResult">
              <el-select v-model="form.qcResult" placeholder="请选择质检结果">
                <el-option
                  v-for="dict in dict.type.mes_qc_result"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="质检状态" prop="qcStatus">
              <el-select v-model="form.qcStatus" placeholder="请选择质检状态">
                <el-option
                  v-for="dict in dict.type.mes_qc_status"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                ></el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <!-- 工序报工数据录入导入对话框 -->
    <el-dialog :title="upload.title" :visible.sync="upload.open" width="400px" append-to-body>
      <el-upload ref="upload" :limit="1" accept=".xlsx, .xls" :headers="upload.headers"
                 :action="upload.url + '?updateSupport=' + upload.updateSupport" :disabled="upload.isUploading"
                 :on-progress="handleFileUploadProgress" :on-success="handleFileSuccess" :auto-upload="false" drag>
        <i class="el-icon-upload"></i>
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <div class="el-upload__tip text-center" slot="tip">
          <div class="el-upload__tip" slot="tip">
            <el-checkbox v-model="upload.updateSupport"/>
            是否更新已经存在的工序报工数据录入数据
          </div>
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
  listProcessReportEntry,
  getProcessReportEntry,
  delProcessReportEntry,
  addProcessReportEntry,
  updateProcessReportEntry,
  importProcessReportEntry,
  importTemplateProcessReportEntry
} from "@/api/mes/processReportEntry";
import {getToken} from "@/utils/auth";
import {listProcessScanReport} from "@/api/mes/processScanReport";

export default {
  name: "ProcessReportEntry",
  dicts: ['mes_qc_status', 'mes_qc_result'],
  data() {
    return {
      //报工列表
      reportList: [],
      reportQuery: {
        pageNum: 1,
        pageSize: 100,
        reportNo: null,
      },
      reportLoading: false,

      //表格展示列
      columns: [
        {key: 0, label: '编号', visible: true},
        {key: 1, label: '报工编号', visible: true},
        {key: 2, label: '工单编号', visible: true},
        {key: 3, label: '工序名称', visible: true},
        {key: 4, label: '物料名称', visible: true},
        {key: 5, label: '规格型号', visible: true},
        {key: 6, label: '单位', visible: true},
        {key: 7, label: '计划数量', visible: true},
        {key: 8, label: '完成数量', visible: true},
        {key: 9, label: '不良数量', visible: true},
        {key: 10, label: '不良原因', visible: true},
        {key: 11, label: '开始时间', visible: true},
        {key: 12, label: '结束时间', visible: true},
        {key: 13, label: '工时', visible: true},
        {key: 14, label: '员工姓名', visible: true},
        {key: 15, label: '班次', visible: true},
        {key: 16, label: '质检结果', visible: true},
        {key: 17, label: '质检状态', visible: true},
        {key: 18, label: '备注', visible: true},
        {key: 19, label: '创建人', visible: true},
        {key: 20, label: '创建时间', visible: true},
        {key: 21, label: '更新时间', visible: true},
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
      // 工序报工数据录入表格数据
      processReportEntryList: [],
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
        materialName: null,
        specification: null,
        employeeName: null,
        shiftName: null,
        qcResult: null,
        qcStatus: null,
        userId: null,
        createTime: null,
      },
      // 表单参数
      form: {},
      // 导出地址
      exportUrl: 'mes/processReportEntry/export',
      // 工序报工数据录入导入参数
      upload: {
        // 是否显示弹出层（工序报工数据录入导入）
        open: false,
        // 弹出层标题（工序报工数据录入导入）
        title: "",
        // 是否禁用上传
        isUploading: false,
        // 是否更新已经存在的工序报工数据录入数据
        updateSupport: 0,
        // 设置上传的请求头部
        headers: {Authorization: "Bearer " + getToken()},
        // 上传的地址
        url: process.env.VUE_APP_BASE_API + "/mes/processReportEntry/importData",
        // 下载模板的地址
        templateUrl: 'mes/processReportEntry/importTemplate'
      },
      // 表单校验
      rules: {
        reportNo: [
          {required: true, message: "报工编号不能为空", trigger: "blur"}
        ],
        workOrderNo: [
          {required: true, message: "工单编号不能为空", trigger: "blur"}
        ],
        processName: [
          {required: true, message: "工序名称不能为空", trigger: "blur"}
        ],
        plannedQty: [
          {required: true, message: "计划数量不能为空", trigger: "blur"}
        ],
        completedQty: [
          {required: true, message: "完成数量不能为空", trigger: "blur"}
        ],
        defectQty: [
          {required: true, message: "不良数量不能为空", trigger: "blur"}
        ],
        durationMinutes: [
          {required: true, message: "工时不能为空", trigger: "blur"}
        ],
        qcResult: [
          {required: true, message: "质检结果不能为空", trigger: "change"}
        ],
        qcStatus: [
          {required: true, message: "质检状态不能为空", trigger: "change"}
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
    this.getReportList();
  },
  methods: {
    /** 查询报工列表 */
    getReportList() {
      this.reportLoading = true;
      listProcessScanReport(this.reportQuery).then(response => {
        this.reportLoading = false;
        this.reportList = response.rows;
      });
    },
    remoteGetReportList(query) {
      this.reportQuery.pageNum = 1;
      this.reportQuery.reportNo = query;
      this.getReportList();
    },
    /** 查询工序报工数据录入列表 */
    getList() {
      this.loading = true;
      this.queryParams.params = {};
      if (null != this.daterangeCreateTime && '' != this.daterangeCreateTime) {
        this.queryParams.params["beginCreateTime"] = this.daterangeCreateTime[0];
        this.queryParams.params["endCreateTime"] = this.daterangeCreateTime[1];
      }
      listProcessReportEntry(this.queryParams).then(response => {
        this.processReportEntryList = response.rows;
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
        materialName: null,
        specification: null,
        unit: null,
        plannedQty: null,
        completedQty: null,
        defectQty: null,
        defectReason: null,
        startTime: null,
        endTime: null,
        durationMinutes: null,
        employeeName: null,
        shiftName: null,
        qcResult: null,
        qcStatus: null,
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
      this.title = "添加工序报工数据录入";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getProcessReportEntry(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改工序报工数据录入";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateProcessReportEntry(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addProcessReportEntry(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除工序报工数据录入编号为"' + ids + '"的数据项？').then(function () {
        return delProcessReportEntry(ids);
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
      }, `processReportEntry_${new Date().getTime()}.xlsx`)
    },
    /** 导入按钮操作 */
    handleImport() {
      this.upload.title = "工序报工数据录入导入";
      this.upload.open = true;
    },
    /** 下载模板操作 */
    importTemplate() {
      this.download(this.upload.templateUrl, {}, `processReportEntry_template_${new Date().getTime()}.xlsx`)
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
    /** 自动计算不良数量 */
    calcDefect() {
      const plannedQty = this.form.plannedQty || 0;
      const completedQty = this.form.completedQty || 0;
      this.form.defectQty = Math.max(0, plannedQty - completedQty);
    }
  }
};
</script>
