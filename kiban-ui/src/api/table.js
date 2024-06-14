import request from '@/utils/request'

export function getList(data) {
  return request({
    url: '/file-object/page',
    method: 'post',
    data
  })
}
