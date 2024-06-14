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

import {computeFileMD5} from "@/utils/calculete-md5";

export default {
  methods: {
    // 计算文件的MD5
    handleSuccess(response, file, fileList) {
      // 所有分片上传成功后的回调
      console.log('All chunks uploaded successfully')
    },
    beforeUpload(response, file, fileList) {
      // 所有分片上传成功后的回调
      console.log('All chunks uploaded successfully')
    },
    handleError(err, file, fileList) {
      // 上传出错的回调
      console.error('Upload error', err)
    },
    httpRequest(options) {
      const file = options.file
      const chunkSize = 100 * 1024 * 1024
      let readFile = file
      if (file.size > chunkSize) {
        readFile = file.slice(0, chunkSize)
      }

      computeFileMD5(readFile, file.size).then(totalMD5 => {
        const featureMd5 = totalMD5
        let offset = 0
        const chunks = Math.ceil(file.size / chunkSize)
        let chunk = 0

        function uploadChunk() {
          const slice = file.slice(offset, offset + chunkSize)
          computeFileMD5(slice,0).then(chunkMd5 => {
            const chunkMd5Value = chunkMd5
            const formData = new FormData()
            formData.append('file', slice)
            formData.append('index', chunk)
            formData.append('totalSharding', chunks)
            formData.append('fileMd5', chunkMd5Value)
            formData.append('featureMd5', featureMd5)

            this.$store.dispatch('file/shardingUpload', formData).then(response => {
              console.log('Chunk upload success', response)
              if (chunk < chunks - 1) {
                offset = (chunk + 1) * chunkSize
                chunk++
                uploadChunk.call(this)
              } else {
                this.manualUpload(featureMd5)
              }
            }).catch(error => {
              console.error('Chunk upload error', error)
            })
          }).catch(error => {
            console.error('Compute MD5 error', error)
          })
        }

        uploadChunk.call(this)
      }).catch(error => {
        console.error('Compute MD5 error', error)
      })

      return false
    }, manualUpload(featureMd5) {
      const formData = new FormData()
      formData.append('featureMd5', featureMd5)
      this.$store.dispatch('file/shardingMerge', formData).then(response => {
        // 处理上传成功的逻辑
        console.log('Upload success:', response.data)
      }).catch(error => {
        // 处理上传失败的逻辑
        console.error('Upload failed:', error)
      })
    }
  }
}

</script>
