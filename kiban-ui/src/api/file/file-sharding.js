import request from '@/utils/request'

export function shardingUpload(data) {
  return request({
    url: '/file-sharding/sharding-upload',
    method: 'post',
    data
  })
}

export function shardingMerge(data) {
  return request({
    url: '/file-sharding/sharding-merge',
    method: 'post',
    data
  })
}
