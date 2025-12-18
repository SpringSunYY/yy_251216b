import request from '@/utils/request'

// 查询报名列表
export function listSignUpInfo(query) {
  return request({
    url: '/manage/signUpInfo/list',
    method: 'get',
    params: query
  })
}

// 查询报名详细
export function getSignUpInfo(id) {
  return request({
    url: '/manage/signUpInfo/' + id,
    method: 'get'
  })
}

// 新增报名
export function addSignUpInfo(data) {
  return request({
    url: '/manage/signUpInfo',
    method: 'post',
    data: data
  })
}

// 修改报名
export function updateSignUpInfo(data) {
  return request({
    url: '/manage/signUpInfo',
    method: 'put',
    data: data
  })
}

//审核报名
export function auditSignUpInfo(data) {
  return request({
    url: '/manage/signUpInfo/audit',
    method: 'put',
    data: data
  })
}

// 删除报名
export function delSignUpInfo(id) {
  return request({
    url: '/manage/signUpInfo/' + id,
    method: 'delete'
  })
}

// 导入报名
export function importSignUpInfo(data) {
  return request({
    url: '/manage/signUpInfo/importData',
    method: 'post',
    data: data
  })
}

// 下载报名导入模板
export function importTemplateSignUpInfo() {
  return request({
    url: '/manage/signUpInfo/importTemplate',
    method: 'post',
    responseType: 'blob'
  })
}
