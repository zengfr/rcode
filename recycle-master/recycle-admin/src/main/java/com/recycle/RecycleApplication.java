package com.recycle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * 启动程序
 * 
 * @author recycle
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class RecycleApplication
{
    public static void main(String[] args)
    {
        // DNS 缓存设置（解决 UnknownHostException 高频出现的问题）
        // 成功解析缓存 300 秒（避免每次请求都做 DNS 查询）
        java.security.Security.setProperty("networkaddress.cache.ttl", "300");
        // 失败解析缓存 10 秒（避免短时间内反复重试失败的域名）
        java.security.Security.setProperty("networkaddress.cache.negative.ttl", "10");

        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(RecycleApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  启动成功   ლ(´ڡ`ლ)ﾞ ");
    }
}