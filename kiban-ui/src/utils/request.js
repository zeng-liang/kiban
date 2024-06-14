import axios from 'axios'
import {Message, MessageBox} from 'element-ui'
import store from '@/store'
import {getToken} from '@/utils/auth'

// 登陆失效等相关的错误列表
const errorList = [10001001, 10001002, 10001003, 10001004, 10001005, 10001006, 10001007, 10001008, 10001009, 10001010, 10001011, 10001012, 10001013, 10001014]
const successCode = 10000000
// 创建axios实例
const service = axios.create({
  baseURL: process.env.VUE_APP_BASE_API, // url = base url + request url
  // withCredentials: true, // send cookies when cross-domain requests
  timeout: 5000 // request timeout
})

// 请求拦截器
service.interceptors.request.use(
  config => {
    // 在发送请求之前做某事

    if (store.getters.token) {
      // let each request carry token
      // ['X-Token'] is a custom headers key
      // please modify it according to the actual situation
      config.headers['Authorization'] = getToken()
    }
    return config
  },
  error => {
    // 做一些请求错误
    console.log(error) // for debug
    return Promise.reject(error)
  }
)

// response interceptor
service.interceptors.response.use(
  /**
   * 如果你想获得http信息，如标题或状态
   * 请返回响应 => 响应
   */

  /**
   * 通过自定义代码确定请求状态
   * 这里只是一个例子
   * 您也可以通过HTTP状态码判断状态
   */
  response => {
    const res = response.data

    // 如果自定义代码未10000000，则判断为错误。
    if (res.code !== successCode) {
      Message({
        message: res.message || '请求错误',
        type: 'error',
        duration: 5 * 1000
      })

      if (errorList.includes(res.code)) {
        // to re-login
        MessageBox.confirm('登陆已经失效，请确认留在此页还是重新登陆', '登陆失效', {
          confirmButtonText: '重新登陆',
          cancelButtonText: '留在此页',
          type: 'warning'
        }).then(() => {
          store.dispatch('user/resetToken').then(() => {
            location.reload()
          })
        })
      }
      return Promise.reject(new Error(res.message || '请求错误'))
    } else {
      return res
    }
  },
  error => {
    console.log('err' + error) // for debug
    Message({
      message: error.message,
      type: 'error',
      duration: 5 * 1000
    })
    return Promise.reject(error)
  }
)

export default service
