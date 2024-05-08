package com.king.minio.utils;

import com.king.minio.domain.entity.MinioObject;
import com.king.minio.domain.mapper.MinioObjectMapper;
import com.king.minio.vo.MinioObjectVO;
import io.minio.*;
import io.minio.messages.DeleteError;
import io.minio.messages.DeleteObject;
import io.minio.messages.Item;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import static com.king.common.constants.ComConstant.SLASH;

/**
 * @author ZengL
 * @description poc测试
 * @since 2022/11/4
 */
@Component
@Slf4j
public class MinioUtil {
    private final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy_MM_dd");
    @Resource
    private MinioClient minioClient;
    @Value("${minio.bucketName}")
    private String bucketName;
    @Resource
    private MinioObjectMapper minioObjectMapper;

    /**
     * 判断bucket是否存在，不存在则创建
     *
     * @param bucketName 桶名称
     */
    public void existBucket(String bucketName) {
        try {
            boolean exists = this.minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (!exists) {
                this.minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 创建存储bucket
     *
     * @param bucketName 存储bucket名称
     * @return Boolean
     */
    public Boolean makeBucket(String bucketName) {
        try {
            this.minioClient.makeBucket(MakeBucketArgs.builder()
                    .bucket(bucketName)
                    .build());
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    /**
     * 删除存储bucket
     *
     * @param bucketName 存储bucket名称
     * @return Boolean
     */
    public Boolean removeBucket(String bucketName) {
        try {
            this.minioClient.removeBucket(RemoveBucketArgs.builder()
                    .bucket(bucketName)
                    .build());
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    /**
     * 上传文件
     *
     * @param filePath      文件路径前缀
     * @param multipartFile 文件
     * @return 上传成功的文件
     * @throws Exception 异常
     */
    public List<String> upload(String filePath, List<MultipartFile> multipartFile) throws Exception {
        this.existBucket(this.bucketName);
        List<String> names = new ArrayList<>(multipartFile.size());
        for (MultipartFile file : multipartFile) {
            //新的文件名
            String fileName = this.getFileName(Objects.requireNonNull(file.getOriginalFilename()));
            this.minioClient.putObject(PutObjectArgs.builder()
                    .bucket(this.bucketName)
                    .object(filePath + fileName)
                    .stream(file.getInputStream(), file.getSize(), -1)
                    .contentType(file.getContentType())
                    .build()
            );
            this.minioObjectMapper.insert(this.createObject(this.bucketName, filePath + fileName, file.getSize()));
            names.add(fileName);
        }
        return names;
    }

    /**
     * 合并文件
     *
     * @param objectsList the list of objects
     * @param fileName    the name of the file
     * @throws Exception 异常
     */
    public void mergeFile(List<String> objectsList, String fileName) throws Exception {
        // 完成上传从缓存目录合并迁移到正式目录
        List<ComposeSource> sourceObjectList = objectsList.stream().map(item -> ComposeSource.builder()
                .bucket(this.bucketName)
                .object(item)
                .build()).collect(Collectors.toList());

        this.minioClient.composeObject(
                ComposeObjectArgs.builder()
                        .bucket(this.bucketName)
                        .object(fileName)
                        .sources(sourceObjectList)
                        .build());
    }

    /**
     * 创建minio对象
     *
     * @param bucketName 通名称
     * @param ObjectName 对象名称
     * @param size       大小
     * @return minio对象
     */
    private MinioObject createObject(String bucketName, String ObjectName, long size) {
        MinioObject minioObject = new MinioObject();
        minioObject.setBucket(bucketName);
        minioObject.setObject(ObjectName);
        minioObject.setSize(size);
        return minioObject;
    }


    /**
     * description: 下载文件
     *
     * @param object 文件名称
     */
    public void downloadLocal(String object) throws IOException {
        File file = new File(object.substring(object.lastIndexOf(SLASH) + 1));
        OutputStream outputStream = null;
        InputStream inputStream = null;
        try {
            outputStream = new FileOutputStream(file);
            this.getObjectStat(this.bucketName, object);
            log.info("下载的对象：" + object);
            inputStream = this.minioClient.getObject(GetObjectArgs.builder().bucket(this.bucketName).object(object).build());
            byte[] buffer = new byte[4096];
            int n;
            while (-1 != (n = inputStream.read(buffer))) {
                outputStream.write(buffer, 0, n);
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
        }

    }

    /**
     * description: 下载文件
     *
     * @param object   对象名称
     * @param fileName 文件名称
     */
    public String downloadLocal(String object, String fileName) throws Exception {
        File file = null;
        OutputStream outputStream = null;
        InputStream inputStream = null;
        try {
            this.getObjectStat(this.bucketName, object);
            file = new File(fileName);
            // 如果父目录不存在，创建父目录
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            outputStream = new FileOutputStream(file);
            log.info("下载的对象：" + object);
            inputStream = this.minioClient.getObject(GetObjectArgs.builder().bucket(this.bucketName).object(object).build());
            byte[] buffer = new byte[4096];
            int n;
            while (-1 != (n = inputStream.read(buffer))) {
                outputStream.write(buffer, 0, n);
            }
        } catch (Exception e) {
            log.error("----------下载文件失败", e);
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
        }
        assert file != null;
        return file.getAbsolutePath();
    }

    /**
     * description: 下载文件
     *
     * @param objects 文件名称
     */
    public void downloadLocalZip(List<String> objects) throws IOException {
        String zipFilepath = System.currentTimeMillis() + ".zip";
        File file = new File(zipFilepath);
        //构建压缩包的输出流
        ZipOutputStream zos = null;
        InputStream in = null;
        try {
            zos = new ZipOutputStream(new FileOutputStream(file));
            for (String object : objects) {
                //构造每一个文件的输入流
                log.info("下载的对象：" + object);
                this.getObjectStat(this.bucketName, object);
                in = this.minioClient.getObject(GetObjectArgs.builder().bucket(this.bucketName).object(object).build());
                this.putZipFile(in, zos, object.substring(object.lastIndexOf(SLASH) + 1));
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        } finally {
            //关闭流
            if (in != null) {
                in.close();
            }
            if (zos != null) {
                zos.flush();
                zos.close();
            }
        }
    }

    /**
     * 将文件下载到本地zip
     *
     * @param objects 对象名称
     */
    public String localZipDownload(List<String> objects) throws IOException {
        String zipFilepath = System.currentTimeMillis() + ".zip";
        File file = new File(zipFilepath);
        //构建压缩包的输出流
        ZipOutputStream zos = null;
        InputStream in = null;
        try {
            zos = new ZipOutputStream(new FileOutputStream(file));
            for (String object : objects) {
                //构造每一个文件的输入流
                this.getObjectStat(this.bucketName, object);
                in = this.minioClient.getObject(GetObjectArgs.builder().bucket(this.bucketName).object(object).build());
                this.putZipFile(in, zos, object.substring(object.lastIndexOf(SLASH) + 1));
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        } finally {
            //关闭流
            if (in != null) {
                in.close();
            }
            if (zos != null) {
                zos.flush();
                zos.close();
            }
        }
        return file.getAbsolutePath();
    }


    /**
     * 查看文件对象
     *
     * @param bucketName 存储bucket名称
     * @param prefix     存储目录
     * @return 存储bucket内文件对象信息
     */
    public List<MinioObjectVO> listObjects(String bucketName, String prefix) {
        Iterable<Result<Item>> results = this.minioClient.listObjects(
                ListObjectsArgs.builder().prefix(prefix).bucket(bucketName).build());
        List<MinioObjectVO> minioObjectVOS = new ArrayList<>();
        try {
            for (Result<Item> result : results) {
                Item item = result.get();
                if (item.isDir()) {
                    minioObjectVOS.addAll(this.listObjects(bucketName, item.objectName()));
                } else {
                    MinioObjectVO vo = new MinioObjectVO();
                    vo.setObjectName(item.objectName());
                    vo.setSize(item.size());
                    minioObjectVOS.add(vo);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return minioObjectVOS;
    }


    /**
     * 批量删除文件对象
     *
     * @param bucketName 存储bucket名称
     * @param objects    对象名称集合
     * @throws Exception 异常
     */
    public void removeObjects(String bucketName, List<String> objects) throws Exception {
        List<DeleteObject> dos = objects.stream().map(DeleteObject::new).collect(Collectors.toList());
        Iterable<Result<DeleteError>> results = this.minioClient.removeObjects(RemoveObjectsArgs.builder().bucket(bucketName).objects(dos).build());
        for (Result<DeleteError> result : results) {
            DeleteError error = result.get();
            System.out.println("Error in deleting object " + error.objectName() + "; " + error.message());
        }
    }

    /**
     * 删除文件对象
     *
     * @param bucketName 存储bucket名称
     * @param object     对象名称
     * @throws Exception 异常
     */
    public void removeObject(String bucketName, String object) throws Exception {
        this.minioClient.removeObject(RemoveObjectArgs.builder().bucket(bucketName).object(object).build());
    }

    /**
     * 获取自定义文件名称
     *
     * @param originalFilename 原始名称
     * @return 编辑后文件名称，时间戳(逆序)_文件名
     */
    private String getFileName(String originalFilename) {
        String prefix = this.DATE_FORMAT.format(new Date()) + "_" + new Random().nextInt(1000) + "_" + System.currentTimeMillis();
        return new StringBuffer(prefix).reverse() + "_" + originalFilename;
    }

    /**
     * 将文件放入压缩流中
     *
     * @param fis       要压缩的文件
     * @param zos       压缩输出流
     * @param entryName 压缩名称
     * @throws IOException 异常
     */
    public void putZipFile(InputStream fis, ZipOutputStream zos, String entryName) throws IOException {
        // 给压缩包中添加文件，并可自定义文件名
        zos.putNextEntry(new ZipEntry(entryName));
        // 文件复制
        int len;
        byte[] b = new byte[4096];
        while ((len = fis.read(b)) != -1) {
            zos.write(b, 0, len);
        }
        log.info("文件压缩成功");
        fis.close();
    }

    /**
     * 获取文件状态
     *
     * @param bucketName 桶
     * @param fileName   文件名
     * @throws Exception 异常
     */
    public void getObjectStat(String bucketName, String fileName) throws Exception {
        this.minioClient.statObject(StatObjectArgs.builder().bucket(bucketName).object(fileName).build());
    }

    /**
     * 获取文件状态
     *
     * @param bucketName 桶
     * @param fileName   文件名
     * @return 文件是否存在
     */
    public boolean objectExists(String bucketName, String fileName) {
        try {
            this.minioClient.statObject(StatObjectArgs.builder().bucket(bucketName).object(fileName).build());
        } catch (Exception e) {
            log.error("----------获取文件状态objectExists失败", e);
            return false;
        }
        return true;
    }

    /**
     * 获取对象的流
     *
     * @param object 对象路径
     * @return 流
     * @throws Exception 异常
     */
    public InputStream getObject(String object) throws Exception {
        this.getObjectStat(this.bucketName, object);
        log.info("获取的对象：" + object);
        return this.minioClient.getObject(GetObjectArgs.builder().bucket(this.bucketName).object(object).build());
    }


}


