package com.king.common.config;

import com.king.common.utils.IpUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestController;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * @author ZengL
 * @since: 2022/11/4
 * @description: swagger配置
 */
@Slf4j
@Configuration
@EnableSwagger2
@ConditionalOnProperty(value = "swagger.enable", havingValue = "true")
public class SwaggerConfig {
    //将swagger的配置文件抽出
    @Value("${server.port}")
    private String port;
    @Value("${swagger.title}")
    private String title;
    @Value("${swagger.contact.name}")
    private String name;
    @Value("${swagger.contact.url}")
    private String url;
    @Value("${swagger.contact.email}")
    private String email;
    @Value("${swagger.version}")
    private String version;
    @Value("${swagger.description}")
    private String description;

    @Bean
    public Docket createRestApi() {
        log.error("swagger 请访问：http://" + IpUtils.getHostIp() + ":" + this.port + "/doc.html");
        log.error("swagger 请访问：http://localhost:" + this.port + "/doc.html");
        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(this.apiInfo())
                .select()
                //为当前包路径,控制器类包
                .apis(RequestHandlerSelectors.withClassAnnotation(RestController.class))
                .apis(RequestHandlerSelectors.basePackage("com.king"))
                .paths(PathSelectors.any())
                .build();
    }

    /**
     * 构建 api文档的详细信息函数,注意这里的注解引用的是哪个
     *
     * @return ApiInfo
     */
    private ApiInfo apiInfo() {
        return new ApiInfoBuilder()
                //页面标题
                .title(this.title)
                //创建人
                .contact(new Contact(this.name, this.url, this.email))
                //版本号
                .version(this.version)
                //描述
                .description(this.description)
                .build();
    }
}
