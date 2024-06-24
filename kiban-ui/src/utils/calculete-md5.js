import SparkMD5 from 'spark-md5'

export function computeFileMD5(file) {
  const readSize = 10 * 1024 * 1024
  return new Promise((resolve, reject) => {
    const fileReader = new FileReader()
    const spark = new SparkMD5.ArrayBuffer()
    let readFile
    if (file.size > readSize) {
      readFile = file.slice(0, readSize)
    } else {
      readFile = file
    }
    // 将文件长度转换为字符串并添加到MD5计算中
    const fileLengthString = file.size.toString();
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
    fileReader.readAsArrayBuffer(readFile)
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


