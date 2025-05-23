import SparkMD5 from 'spark-md5'

export function computeFileMD5(file, fileSize) {
  return new Promise((resolve, reject) => {
    const fileReader = new FileReader()
    const spark = new SparkMD5.ArrayBuffer()
    // 将文件长度转换为字符串并添加到MD5计算中
    const fileLengthString = fileSize.toString();
    const fileLengthBytes = new TextEncoder().encode(fileLengthString);
    spark.append(fileLengthBytes);
    fileReader.onload = (e) => {
      const arrayBuffer = e.target.result
      spark.append(arrayBuffer)
      const md5 = spark.end()
      resolve(md5)
    }
    fileReader.onerror = (e) => {
      reject(e)
    }
    fileReader.readAsArrayBuffer(file)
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


