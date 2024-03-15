package com.king.poc.job;

import com.xxl.job.core.biz.model.ReturnT;
import com.xxl.job.core.handler.IJobHandler;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author ZengL
 * @since: 2023/5/15
 * @description: JobHandler
 */
@Component
@Slf4j
public class DemoJobClassHandler extends IJobHandler {

    @Override
    @XxlJob("DemoJobClassHandler")
    public ReturnT<String> execute(String s) {
        log.info("ClassHandler execute start...");
        log.error("XXL-JOB执行成功");
        log.info("ClassHandler execute end...");
        return ReturnT.SUCCESS;
    }
}
