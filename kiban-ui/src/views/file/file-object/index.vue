<template>
  <el-upload
    action="#"
    :before-upload="beforeUpload"
    :http-request="httpRequest"
    :on-success="handleSuccess"
    :on-error="handleError"
    :auto-upload="true"
  >
    <el-button size="small" type="primary">点击上传</el-button>
  </el-upload>
</template>

<script>
import { httpRequest } from '@/utils/file-upload'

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
      httpRequest(options)
    }
  }
}

</script>
