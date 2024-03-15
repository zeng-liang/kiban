package com.king.poc.setup;

import com.king.poc.domain.service.IPocService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.concurrent.CompletableFuture;


/**
 * @author ZengL
 * @since: 2023/11/21
 * @description: poc数据初始化
 */
@Slf4j
@Component
@Order(1)
@Transactional(rollbackFor = Exception.class)
public class InitCommon implements CommandLineRunner {

    @Resource
    private IPocService pocService;

    @Override
    public void run(String... args) {
        CompletableFuture.runAsync(this::initPoc);
    }

    /**
     * poc数据初始化
     */
    private void initPoc() {
        this.pocService.initPocData(1L, "20154225", "zengliang");
        this.pocService.initPocData(2L, "20154224", "duanjinglin");
    }

}
