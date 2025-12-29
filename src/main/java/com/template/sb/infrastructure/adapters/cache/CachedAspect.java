package com.template.sb.infrastructure.adapters.cache;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.aspectj.lang.reflect.MethodSignature;

import com.template.sb.shared.cache.Cached;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import com.fasterxml.jackson.databind.JavaType;

@Aspect
@Component
@RequiredArgsConstructor
public class CachedAspect {

        private final RedisService redisService;
        private final ObjectMapper objectMapper;
        private final CacheUtilsService cacheUtilsService;

        @Around("@annotation(cached)")
        public Object intercept(
                        ProceedingJoinPoint joinPoint,
                        Cached cached) throws Throwable {

                HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes())
                                .getRequest();

                String key = this.cacheUtilsService.getKey(cached.key().getValue(), request);

                Object cachedValue = this.redisService.get(key);
                if (cachedValue != null) {
                MethodSignature signature = (MethodSignature) joinPoint.getSignature();

                JavaType javaType = objectMapper.getTypeFactory()
                        .constructType(signature.getReturnType());
                        System.out.println("Retorning cached value for key: " + key);
                return objectMapper.convertValue(cachedValue, javaType);
                }

                Object result = joinPoint.proceed();

                this.redisService.set(key, result, cached.ttl().getSeconds());

                return result;
        }
}