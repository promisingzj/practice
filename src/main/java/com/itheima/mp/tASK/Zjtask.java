package com.itheima.mp.tASK;

import com.itheima.mp.service.ITbUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 定时任务组件类
 *
 * <p>该类负责执行系统中的定时任务，主要用于定期处理用户相关的业务逻辑。
 * 使用Spring的@Scheduled注解来配置任务的执行时间。</p>
 *
 * <p>技术特点：</p>
 * <ul>
 *   <li>使用@Component注解标记为Spring组件，由Spring容器管理</li>
 *   <li>使用@RequiredArgsConstructor注解自动生成构造函数进行依赖注入</li>
 *   <li>使用Cron表达式精确控制任务执行时间</li>
 * </ul>
 *
 * @author 张杰
 * @version 1.0
 * @since 2024
 */
@Component
@RequiredArgsConstructor
public class Zjtask {

    /**
     * 用户服务接口
     *
     * <p>通过构造函数注入的方式获取用户服务实例，用于执行用户相关的业务操作。
     * 使用final关键字确保服务实例的不可变性，提高代码的安全性。</p>
     */
    private final ITbUserService tbUserService;



    /**
     * 定时执行的任务方法
     *
     * <p>该方法每5秒执行一次，用于定期处理用户数据相关的业务逻辑。
     * 当前实现包括打印执行日志和调用用户服务的列表查询方法。</p>
     *
     * <p>Cron表达式说明："0/5 * * * * ?"</p>
     * <ul>
     *   <li>第1位(0/5)：秒，从0秒开始，每5秒执行一次</li>
     *   <li>第2位(*)：分钟，任意分钟</li>
     *   <li>第3位(*)：小时，任意小时</li>
     *   <li>第4位(*)：日期，任意日期</li>
     *   <li>第5位(*)：月份，任意月份</li>
     *   <li>第6位(?)：星期，不指定</li>
     * </ul>
     *
     * <p>执行流程：</p>
     * <ol>
     *   <li>输出任务执行日志到控制台</li>
     *   <li>调用用户服务的list()方法获取用户列表</li>
     * </ol>
     *
     * <p>注意事项：</p>
     * <ul>
     *   <li>该方法为无参数、无返回值的void方法</li>
     *   <li>方法执行时间应尽量短，避免影响后续任务的执行</li>
     *   <li>如果方法执行时间超过5秒，可能会导致任务堆积</li>
     *   <li>建议在生产环境中使用日志框架替代System.out.println</li>
     * </ul>
     *
     * @throws RuntimeException 当用户服务调用失败时可能抛出运行时异常
     */
    @Scheduled(cron = "0/5 * * * * ?")
    public void task(){
        // 输出任务执行日志，便于监控任务运行状态
        System.out.println("执行定时任务");

        // 调用用户服务的列表查询方法，执行具体的业务逻辑
        tbUserService.list();
    }
}
