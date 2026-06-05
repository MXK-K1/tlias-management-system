//package com.tlias.aop;
//
//import com.tlias.pojo.OperateLog;
//import com.tlias.mapper.OperateLogMapper;
//import com.tlias.utils.CurrentHolder;
//import lombok.extern.slf4j.Slf4j;
//import org.aspectj.lang.ProceedingJoinPoint;
//import org.aspectj.lang.annotation.Around;
//import org.aspectj.lang.annotation.Aspect;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDateTime;
//import java.util.Arrays;
//
//@Slf4j
//@Aspect
//@Component
//public class OperationLogAspect {
//
//    @Autowired
//    private OperateLogMapper operateLogMapper;
//
//    /**
//     * 环绕通知，用于记录操作日志
//     * 切入点表达式匹配com.tlias.controller包下所有类中以add、delete、update开头的方法
//     */
//    @Around("@annotation(com.tlias.anno.OperationLog)")
//    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
//        // 1. 记录方法执行开始时间
//        long startTime = System.currentTimeMillis();
//
//        try {
//            // 执行目标方法
//            Object result = joinPoint.proceed();
//
//            // 2. 计算方法执行耗时
//            long costTime = System.currentTimeMillis() - startTime;
//
//            // 构建日志实体
//            OperateLog olog = new OperateLog();
//            olog.setOperateEmpId(getCurrentEmpId()); // 这里需要你根据实际情况获取当前用户ID
//            olog.setOperateTime(LocalDateTime.now());
//            olog.setClassName(joinPoint.getTarget().getClass().getName());
//            olog.setMethodName(joinPoint.getSignature().getName());
//            olog.setMethodParams(Arrays.toString(joinPoint.getArgs()));
//            olog.setReturnValue(result != null ? result.toString() : "void");
//            olog.setCostTime(costTime);
//
//            // 保存日志
//            log.info("记录操作日志：{}", olog);
//
//            // 4. 保存日志到数据库
//            operateLogMapper.insert(olog);
//
//            return result;
//        } catch (Exception e) {
//            log.error("记录操作日志失败", e);
//            throw e; // 继续抛出异常，不影响原有业务逻辑
//        }
//    }
//
//    /**
//     * 获取当前操作人ID
//     * 实际项目中，这里应该从会话或ThreadLocal中获取当前登录用户的ID
//     */
//    private Integer getCurrentEmpId() {
//        return CurrentHolder.getCurrentId();
//    }
//}
