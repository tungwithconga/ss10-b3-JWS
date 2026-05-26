package ra.ss10b3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* ra.ss10b3.service.InventoryService.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();
            long time = System.currentTimeMillis() - start;
            if (time > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", joinPoint.getSignature().getName(), time);
            } else {
                log.info("Hàm {} chạy mất {} ms", joinPoint.getSignature().getName(), time);
            }
            return result;
        } catch (Exception e) {
            log.error("Lỗi hệ thống tại hàm {}", joinPoint.getSignature().getName(), e);
            throw e;
        }
    }
}
