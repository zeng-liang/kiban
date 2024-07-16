<template>
  <el-upload
    action="#"
    :before-upload="beforeUpload"
    :http-request="httpRequest"
    :on-success="handleSuccess"
    :on-error="handleError"
    :auto-upload="true"
  >
    <el-button type="primary">上传<i class="el-icon-upload el-icon--right"></i></el-button>
  </el-upload>
</template>

<script>

import {computeChunkMD5, computeFileMD5} from "@/utils/calculete-md5";

export default {
  methods: {
    // 计算文件的MD5
    handleSuccess(response, file, fileList) {
      // 所有分片上传成功后的回调
      console.log('已成功上传所有块')
    },
    beforeUpload(response, file, fileList) {
      // 所有分片上传成功后的回调
      console.log('已成功上传所有块')
    },
    handleError(err, file, fileList) {
      // 上传出错的回调
      console.error('上传错误', err)
    },
    httpRequest(options) {
      const file = options.file
      const chunkSize = 100 * 1024 * 1024
      const readSize = 10 * 1024 * 1024
      let readFile = file;
      if (file.size > readSize) {
        readFile = file.slice(0, readSize)
      }
      computeFileMD5(readFile,file.size).then(totalMD5 => {
        console.log('特征MD5为：' + totalMD5)
        const featureMd5 = totalMD5
        const chunks = Math.ceil(file.size / chunkSize)
        this.initFile(chunks,featureMd5)

        let offset = 0
        let chunk = 0

        function uploadChunk() {
          const slice = file.slice(offset, offset + chunkSize)
          computeChunkMD5(slice).then(chunkMd5 => {
            console.log('分片MD5为：' + chunkMd5)
            const chunkMd5Value = chunkMd5
            const formData = new FormData()
            formData.append('file', slice)
            formData.append('index', chunk)
            formData.append('totalSharding', chunks)
            formData.append('fileMd5', chunkMd5Value)
            formData.append('featureMd5', featureMd5)

            this.$store.dispatch('file/shardingUpload', formData).then(response => {
              if (chunk < chunks - 1) {
                offset = (chunk + 1) * chunkSize
                chunk++
                uploadChunk.call(this)
              } else {
                this.shardingMerge(featureMd5)
              }
            }).catch(error => {
              console.error('Chunk上传错误', error)
            })
          }).catch(error => {
            console.error('计算MD5错误', error)
          })
        }
        uploadChunk.call(this)
      }).catch(error => {
        console.error('计算MD5错误', error)
      })

      return false
    },
    shardingMerge(featureMd5) {
      const formData = new FormData()
      formData.append('featureMd5', featureMd5)
      this.$store.dispatch('file/shardingMerge', formData).then(response => {
        // 处理上传成功的逻辑
        console.log('上传成功:', response.data)
      }).catch(error => {
        // 处理上传失败的逻辑
        console.error('上传失败:', error)
      })
    },
    initFile(chunks,featureMd5) {
      const formData = new FormData()
      formData.append('totalSharding', chunks)
      formData.append('featureMd5', featureMd5)
      this.$store.dispatch('file/initFile', formData).then(response => {
        // 处理上传成功的逻辑
        console.log('上传成功:', response.data)
      }).catch(error => {
        // 处理上传失败的逻辑
        console.error('上传失败:', error)
      })
    }
  }
}

</script>
