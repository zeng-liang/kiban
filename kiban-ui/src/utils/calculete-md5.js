import SparkMD5 from 'spark-md5'

export function computeFileMD5(file, fileSize) {
  return new Promise((resolve, reject) => {
    const spark = new SparkMD5()
    const reader = new FileReader()
    reader.onload = (e) => {
      const arrayBuffer = e.target.result
      spark.append(arrayBuffer)
      if (Object.keys(fileSize) !== null && fileSize > 0) {
        spark.append(fileSize)
      }
      const md5 = spark.end()
      resolve(md5)
    }
    reader.onerror = (e) => {
      reject(e)
    }
    reader.readAsArrayBuffer(file)
  })

}

