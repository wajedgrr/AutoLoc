package tn.esprit.wajedguermessi4emiot3.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect
{
    // Intercepte toute exception levée par une méthode de la couche "service"
    @AfterThrowing(
            pointcut = "execution(* tn.esprit.wajedguermessi4emiot3.Services.Impls.*Service.*(..))",
            throwing = "exception")
    public void logException(JoinPoint joinPoint, Throwable exception)
    {
        log.error("ERREUR dans la méthode {}.{}() : {} - {}",
                joinPoint.getSignature().getDeclaringType().getSimpleName(),
                joinPoint.getSignature().getName(),
                exception.getClass().getSimpleName(),
                exception.getMessage());
    }
}
