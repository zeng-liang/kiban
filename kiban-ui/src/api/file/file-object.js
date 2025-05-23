import request from '@/utils/request'

export function shardingUpload(data) {
  return request({
    url: '/file-object/upload',
    method: 'post',
    data
  })
}

