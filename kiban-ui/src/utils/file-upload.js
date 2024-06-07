import SparkMD5 from 'spark-md5'
import axios from 'axios'
import {getToken} from '@/utils/auth'

export function computeFileMD5(file) {
  const readSize = 10 * 1024 * 1024
  return new Promise((resolve, reject) => {
    const fileReader = new FileReader()
    const spark = new SparkMD5()
    const readFile = file.slice(0, readSize)
    fileReader.readAsArrayBuffer(readFile)
    fileReader.onload = (e) => {
      const arrayBuffer = e.target.result
      spark.append(arrayBuffer)
      spark.append(file.size)
      const md5 = spark.end()
      resolve(md5)
    }
    fileReader.onerror = (e) => {
      reject(e)
    }
  })
}

export function computeChunkMD5(chunk) {
  return new Promise((resolve, reject) => {
    const spark = new SparkMD5.ArrayBuffer()
    const reader = new FileReader()
    reader.onload = (e) => {
      const arrayBuffer = e.target.result
      spark.append(arrayBuffer)
      const md5 = spark.end()
      resolve(md5)
    }
    reader.onerror = (e) => {
      reject(e)
    }
    reader.readAsArrayBuffer(chunk)
  })
}

export function httpRequest(options) {
  const file = options.file
  const uploadUrl = process.env.VUE_APP_BASE_API + '/file-sharding/sharding-upload'

  computeFileMD5(file).then(totalMD5 => {
    const featureMd5 = totalMD5

    const chunkSize = 100 * 1024 * 1024
    let offset = 0
    const chunks = Math.ceil(file.size / chunkSize)
    let chunk = 0

    function uploadChunk() {
      const slice = file.slice(offset, offset + chunkSize)
      console.log(slice)

      computeChunkMD5(slice).then(chunkMd5 => {
        const chunkMd5Value = chunkMd5
        console.log(chunkMd5Value)

        const formData = new FormData()
        formData.append('file', slice)
        formData.append('index', chunk)
        formData.append('totalSharding', chunks)
        formData.append('fileMd5', chunkMd5Value)
        formData.append('featureMd5', featureMd5)

        axios.post(uploadUrl, formData, {
          headers: {
            Authorization: getToken(),
            'Content-Type': 'multipart/form-data'
          }
        }).then(response => {
          console.log('Chunk upload success', response)
          if (chunk < chunks - 1) {
            offset = (chunk + 1) * chunkSize
            chunk++
            uploadChunk.call(this)
          } else {
            manualUpload(featureMd5)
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
}

export function manualUpload(featureMd5) {
  const mergeUrl = process.env.VUE_APP_BASE_API + '/file-sharding/sharding-merge'

  // 创建 FormData 实例，并添加文件
  const formData = new FormData()
  formData.append('featureMd5', featureMd5)

  axios.post(mergeUrl, formData, {
    headers: {
      Authorization: getToken(),
      'Content-Type': 'application/json'
    }
  }).then(response => {
    // 处理上传成功的逻辑
    console.log('Upload success:', response.data)
  }).catch(error => {
    // 处理上传失败的逻辑
    console.error('Upload failed:', error)
  })
}

