import request from '@/utils/request'

// 查询工序报工数据录入列表
export function listProcessReportEntry(query) {
  return request({
    url: '/mes/processReportEntry/list',
    method: 'get',
    params: query
  })
}

// 查询工序报工数据录入详细
export function getProcessReportEntry(id) {
  return request({
    url: '/mes/processReportEntry/' + id,
    method: 'get'
  })
}

// 新增工序报工数据录入
export function addProcessReportEntry(data) {
  return request({
    url: '/mes/processReportEntry',
    method: 'post',
    data: data
  })
}

// 修改工序报工数据录入
export function updateProcessReportEntry(data) {
  return request({
    url: '/mes/processReportEntry',
    method: 'put',
    data: data
  })
}

// 删除工序报工数据录入
export function delProcessReportEntry(id) {
  return request({
    url: '/mes/processReportEntry/' + id,
    method: 'delete'
  })
}

// 导入工序报工数据录入
export function importProcessReportEntry(data) {
  return request({
    url: '/mes/processReportEntry/importData',
    method: 'post',
    data: data
  })
}

// 下载工序报工数据录入导入模板
export function importTemplateProcessReportEntry() {
  return request({
    url: '/mes/processReportEntry/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
