package com.itheima.mp;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@EnableScheduling
@SpringBootApplication
@MapperScan("com.itheima.mp.mapper")
public class ZjPracticeApplication {
    public static void main(String[] args) {
    SpringApplication.run(ZjPracticeApplication.class, args);
        System.out.println("启动成功");


}


}
