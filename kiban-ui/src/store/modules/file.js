import {initFile, shardingMerge, shardingUpload} from '@/api/file/file-sharding'

const actions = {
  initFile({commit}, data) {
    return new Promise((resolve, reject) => {
      initFile(data).then(response => {
        const {body} = response
        resolve(body)
      }).catch(error => {
        reject(error)
      })
    })
  },
  shardingUpload({commit}, data) {
    return new Promise((resolve, reject) => {
      shardingUpload(data).then(response => {
        const {body} = response
        resolve(body)
      }).catch(error => {
        reject(error)
      })
    })
  },
  shardingMerge({commit}, data) {
    return new Promise((resolve, reject) => {
      shardingMerge(data).then(response => {
        const {body} = response
        resolve(body)
      }).catch(error => {
        reject(error)
      })
    })
  },
}

export default {
  namespaced: true,
  actions
}

