import request from '@/utils/request'

// 查询工序扫码报工列表
export function listProcessScanReport(query) {
  return request({
    url: '/mes/processScanReport/list',
    method: 'get',
    params: query
  })
}

// 查询工序扫码报工详细
export function getProcessScanReport(id) {
  return request({
    url: '/mes/processScanReport/' + id,
    method: 'get'
  })
}

// 新增工序扫码报工
export function addProcessScanReport(data) {
  return request({
    url: '/mes/processScanReport',
    method: 'post',
    data: data
  })
}

// 修改工序扫码报工
export function updateProcessScanReport(data) {
  return request({
    url: '/mes/processScanReport',
    method: 'put',
    data: data
  })
}

// 删除工序扫码报工
export function delProcessScanReport(id) {
  return request({
    url: '/mes/processScanReport/' + id,
    method: 'delete'
  })
}

// 导入工序扫码报工
export function importProcessScanReport(data) {
  return request({
    url: '/mes/processScanReport/importData',
    method: 'post',
    data: data
  })
}

// 下载工序扫码报工导入模板
export function importTemplateProcessScanReport() {
  return request({
    url: '/mes/processScanReport/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
