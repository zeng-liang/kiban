import request from '@/utils/request'

export function login(data) {
  return request({
    url: '/auth/login',
    method: 'post',
    data
  })
}

/**
 * 获取验证码
 */
export function getCaptcha() {
  return request({
    url: '/auth/captcha-fetch',
    method: 'get'
  })
}

/**
 * 获取验证码
 */
export function getSysInfo() {
  return request({
    url: '/auth/sys-info',
    method: 'get'
  })
}

export function getInfo(token) {
  return request({
    url: '/auth/user-info',
    method: 'get',
    params: { token }
  })
}

export function logout() {
  return request({
    url: '/auth/logout',
    method: 'post'
  })
}
