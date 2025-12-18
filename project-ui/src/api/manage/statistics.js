import request from '@/utils/request'

//项目统计
export function projectStatistics(query) {
  return request({
    url: '/manage/statistics/project',
    method: 'get',
    params: query
  })
}

//报名统计
export function signUpStatistics(query) {
  return request({
    url: '/manage/statistics/signUp',
    method: 'get',
    params: query
  })
}
