package com.tlias.aop;

import com.tlias.mapper.OperateLogMapper;
import com.tlias.pojo.OperateLog;
import com.tlias.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class OperationLogAspect2 {
    @Autowired
    OperateLogMapper operateLogMapper;

    @Around("@annotation(com.tlias.anno.OperationLog)")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("OperationLogAspect2,recordLog运行...");
        //记录当前时间,类型为LocalDateTime
        long startTime = System.currentTimeMillis();
        try {
            //运行目标方法
            Object result = joinPoint.proceed();

            long costTime = System.currentTimeMillis() - startTime;

            //封装日志数据
            OperateLog olog = new OperateLog();
            olog.setOperateEmpId(CurrentHolder.getCurrentId());
            olog.setOperateTime(LocalDateTime.now());
            olog.setCostTime(costTime);
            olog.setClassName(joinPoint.getTarget().getClass().getName());
            olog.setMethodName(joinPoint.getSignature().getName());
            olog.setMethodParams(Arrays.toString(joinPoint.getArgs()));
            olog.setReturnValue(result != null ? result.toString() : "void");

            //保存日志
            log.info("OperationLogAspect2,recordLog记录操作日志：{}", olog);
            operateLogMapper.insert(olog);

            return result;
        } catch (Throwable e) {
            log.error("OperationLogAspect2,recordLog记录操作日志失败", e);
            throw e;
        }


    }

}
