package com.king.file.utils;

import com.alibaba.fastjson.JSONObject;
import com.king.file.dto.MinioMetrics;
import com.king.file.dto.MinioServer;
import io.minio.http.HttpUtils;
import lombok.extern.slf4j.Slf4j;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;


/**
 * 该工具类主要用于获取 minio 存储的相关监控信息，可通过
 * {@link #getMinioMetrics()} 获取基本指标信息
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
     * 获取 minio 基本存储指标信息
     * 返回结果示例：
     *
     * @return 返回minio 监控指标信息
     */
    private MinioMetrics getMinioMetrics() {
        Request metricsRequest = new Request.Builder()
                .url(this.console + this.metricsUrl)
                .addHeader("Cookie", this.getMinioToken())
                .build();

        Response response = this.execute(metricsRequest);
        if (response == null) {
            return null;
        }
        MinioMetrics metrics = null;
        try {
            String body = Objects.requireNonNull(response.body()).string();
            metrics = JSONObject.parseObject(body, MinioMetrics.class);
        } catch (IOException e) {
            log.error("处理minio metrics 响应结果出错！", e);
        }
        return metrics;
    }

    /**
     * 获取 minio 服务节点信息
     */
    private List<MinioServer> getMinioServers() {
        return this.getMinioMetrics().getServers();
    }

    /**
     * 获取请求 token
     */
    private String getMinioToken() {

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("secretKey", this.secretKey);
        jsonObject.put("accessKey", this.accessKey);
        String credentials = jsonObject.toString();

        RequestBody requestBody = RequestBody.create(MediaType.parse("application/json"), credentials);

        Request loginRequest = new Request.Builder()
                .url(this.console + this.loginUrl)
                .post(requestBody)
                .build();
        String token = "";
        try {
            Response response = this.execute(loginRequest);
            if (response == null) {
                return "";
            }
            String headerCookie = response.headers().get("Set-Cookie");
            assert headerCookie != null;
            String[] cookies = headerCookie.split(";");
            token = cookies[0];
        } catch (Exception e) {
            log.error("获取minio token 出错！", e);
        }
        return token;
    }


    /**
     * 执行 指定 request 请求
     *
     * @param request 包含请求地址和参数信息
     * @return 返回请求响应结果
     */
    private Response execute(Request request) {
        Response response = null;
        try {
            response = this.getDefaultOkHttpClient()
                    .newCall(request)
                    .execute();
        } catch (IOException e) {
            log.error("获取minio token 出错！", e);
        }
        return response;
    }


    /**
     * 获取 默认 OkHttpClient
     */
    private OkHttpClient getDefaultOkHttpClient() {
        return HttpUtils.newDefaultHttpClient(TimeUnit.MINUTES.toMillis(5),
                TimeUnit.MINUTES.toMillis(5), TimeUnit.MINUTES.toMillis(5));
    }

}
