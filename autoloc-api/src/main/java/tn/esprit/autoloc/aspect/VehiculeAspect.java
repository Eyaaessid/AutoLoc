package tn.esprit.autoloc.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class VehiculeAspect {

    @After("execution(* tn.esprit.autoloc.service.VehiculeServiceImpl.*(..))")
    public void logMethodEntry(JoinPoint joinPoint) {
        log.info("In method : {}", joinPoint.getSignature().getName());
    }

    @Around("execution(* tn.esprit.autoloc.service.VehiculeServiceImpl.findAll(..))")
    public Object profile(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = pjp.proceed();
        long elapsed = System.currentTimeMillis() - start;
        log.info("Method execution time: {} milliseconds.", elapsed);
        return result;
    }
}
