package com.king.system.job;

import com.king.system.setup.InitCommonSystem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Date;
import java.util.concurrent.CompletableFuture;

import static com.king.common.constants.DateConstant.DATE_FORMAT_YMDHMS;

/**
 * @author ZengL
 */
@Slf4j
@Component
public class RefreshComAuthJob {

    @Resource
    private InitCommonSystem initCommonSystem;

    /**
     * 默认每5分钟刷新一次redis的角色资源权限关系
     */
    @Scheduled(cron = "0 0/5 * * * ?")
    public void doJob() {
        try {
            log.info("定时刷新redis的角色资源权限关系，" + " 当前时间：" + DATE_FORMAT_YMDHMS.format(new Date()));
            CompletableFuture.runAsync(() -> this.initCommonSystem.loadRoleAuthority(null));
        } catch (Exception e) {
            log.error("定时刷新redis的角色资源权限关系定时任务出错" + e.getMessage(), e);
        }
    }
}
