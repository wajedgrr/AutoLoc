package tn.esprit.wajedguermessi4emiot3.Config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect
{
    // Toutes les méthodes des classes de la couche "service"
    @Pointcut("execution(* tn.esprit.wajedguermessi4emiot3.Services.Impls.*Service.*(..))")
    public void coucheService()
    {}

    // Avant chaque méthode : nom de la méthode + valeurs des paramètres
    @Before("coucheService()")
    public void logAvant(JoinPoint joinPoint)
    {
        String[] noms = ((org.aspectj.lang.reflect.MethodSignature) joinPoint.getSignature()).getParameterNames();
        Object[] valeurs = joinPoint.getArgs();

        StringBuilder params = new StringBuilder();
        for (int i = 0; i < valeurs.length; i++)
        {
            if (i > 0) params.append(", ");
            params.append(noms != null ? noms[i] : "arg" + i).append("=").append(valeurs[i]);
        }

        log.info("Avant : appel de la méthode {}() avec paramètres [{}]",
                joinPoint.getSignature().getName(), params);
    }

    // Après chaque méthode (succès ou exception) : nom de la méthode terminée
    @After("coucheService()")
    public void logApres(JoinPoint joinPoint)
    {
        log.info("Après : fin d'exécution de la méthode {}()", joinPoint.getSignature().getName());
    }
}
