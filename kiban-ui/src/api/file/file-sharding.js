import request from '@/utils/request'

export function initFile(data) {
  return request({
    url: '/file-sharding/init-file',
    method: 'post',
    data
  })
}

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
