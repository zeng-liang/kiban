package com.king.file.utils;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.king.file.dto.MinioMetrics;
import com.king.file.dto.MinioServer;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.util.List;


/**
 * 该工具类主要用于获取 minio 存储的相关监控信息，可通过
 * {@link #getInfo(String)} ()} 获取基本指标信息
 *
 * @author ZengL
 * @date 2023-05-12 13:00
 */
@Slf4j
@Component
public class MinioMetricsUtil {

    @Value("${s3.console}")
    private String console;
    @Value("${s3.accessKey}")
    private String accessKey;
    @Value("${s3.secretKey}")
    private String secretKey;
    @Value("${s3.loginUrl}")
    private String loginUrl;
    @Value("${s3.metricsUrl}")
    private String metricsUrl;

    /**
     * 获取 minio 总存储空间
     */
    public Long getMinioTotalApace() {
        List<MinioServer> serverList = this.getMinioServers();
        if (CollectionUtils.isEmpty(serverList)) {
            return 0L;
        }
        return serverList.stream().mapToLong(server -> server.getDrives().get(0).getTotalSpace()).sum();
    }

    /**
     * 获取 minio 已使用存储空间
     */
    public Long getMinioUsedApace() {
        List<MinioServer> serverList = this.getMinioServers();
        if (CollectionUtils.isEmpty(serverList)) {
            return 0L;
        }
        return serverList.stream().mapToLong(server -> server.getDrives().get(0).getUsedSpace()).sum();
    }

    /**
     * 获取 minio 空闲存储空间
     */
    public Long getMinioAvailableApace() {
        List<MinioServer> serverList = this.getMinioServers();
        if (CollectionUtils.isEmpty(serverList)) {
            return 0L;
        }
        return serverList.stream().mapToLong(server -> server.getDrives().get(0).getAvailableSpace()).sum();
    }


    /**
     * 获取 minio 服务节点信息
     */
    private List<MinioServer> getMinioServers() {
        String token = this.login();
        return this.getInfo(token).getServers();
    }


    private MinioMetrics getInfo(String token) {
        MinioMetrics metrics = null;
        try {

            // 创建登录请求
            HttpGet getRequest = new HttpGet(this.console + this.metricsUrl);
            // 设置请求的内容类型为JSON
            getRequest.setHeader("Cookie", token);
            CloseableHttpResponse response = execute(getRequest);
            String responseBody = EntityUtils.toString(response.getEntity());
            System.err.println(responseBody);
            metrics = JSONObject.parseObject(responseBody, MinioMetrics.class);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return metrics;
    }

    private String login() {
        try {
            // 创建登录请求
            HttpPost loginRequest = new HttpPost(this.console + this.loginUrl);
            // 设置请求的内容类型为JSON
            loginRequest.setHeader("Content-Type", "application/json");
            // 创建登录请求的JSON数据
            JSONObject jsonData = new JSONObject();
            jsonData.put("secretKey", this.secretKey);
            jsonData.put("accessKey", this.accessKey);
            String credentials = jsonData.toString();
            // 设置请求体
            StringEntity requestEntity = new StringEntity(credentials);
            loginRequest.setEntity(requestEntity);
            // 获取并打印响应内容
            CloseableHttpResponse response = execute(loginRequest);
            String responseBody = response.getHeaders("Set-Cookie")[0].toString();
            if (StringUtils.isNotBlank(responseBody)) {
                System.err.println(responseBody.split(": ")[1]);
                return responseBody.split(": ")[1];
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return null;
    }

    /**
     * 执行 指定 request 请求
     *
     * @param request 包含请求地址和参数信息
     * @return 返回请求响应结果
     */
    public static CloseableHttpResponse execute(HttpUriRequest request) {
        // 创建HttpClient实例
        CloseableHttpClient httpClient = HttpClients.createDefault();
        try {
            // 发送登录请求
            CloseableHttpResponse response = httpClient.execute(request);

            if (ObjectUtil.isNotNull(response)) {
                return response;
            }
            // 关闭响应
            response.close();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

}
