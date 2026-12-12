package tn.esprit.wajedguermessi4emiot3.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect
{
    private static final long SEUIL_MS = 1000;

    // Intercepte toutes les méthodes de la couche "service"
    @Around("execution(* tn.esprit.wajedguermessi4emiot3.Services.Impls.*Service.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable
    {
        String methode = joinPoint.getSignature().getName();
        long debut = System.currentTimeMillis();
        try
        {
            // Exécution de la méthode interceptée ; on retourne son résultat
            return joinPoint.proceed();
        }
        finally
        {
            long duree = System.currentTimeMillis() - debut;
            log.info("Temps d'exécution de {}() : {} ms", methode, duree);
            if (duree > SEUIL_MS)
            {
                log.warn("ATTENTION : la méthode {}() est lente ({} ms > {} ms)", methode, duree, SEUIL_MS);
            }
        }
    }
}
