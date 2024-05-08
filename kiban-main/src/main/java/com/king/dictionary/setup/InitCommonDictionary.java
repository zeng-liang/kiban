package com.king.dictionary.setup;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.concurrent.CompletableFuture;


/**
 * 初始化角色和权限的关系
 *
 * @author: ZengL
 * @description 初始化角色和权限的关系
 * @since 2024/3/7
 */
@Slf4j
@Component
@Order(3)
@Transactional(rollbackFor = Exception.class)
public class InitCommonDictionary implements CommandLineRunner {

    @Resource
    private InitAddress initAddress;

    @Override
    public void run(String... args) {
        CompletableFuture.runAsync(this::initCommonDictionary);
    }

    private void initCommonDictionary() {
        log.error("开始加载initCommonDictionary");
        this.initAddress.initDictionaryType();
        this.initAddress.initDictionaryItem();
        log.error("结束加载initCommonDictionary");
    }
}
