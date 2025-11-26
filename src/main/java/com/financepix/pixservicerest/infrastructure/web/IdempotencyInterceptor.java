package com.financepix.pixservicerest.infrastructure.web;

import com.financepix.pixservicerest.domain.repository.IdempotencyRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class IdempotencyInterceptor implements HandlerInterceptor {

    private static final String HEADER_NAME = "X-Idempotency-Key";

    private final IdempotencyRepository idempotencyRepository;

    public IdempotencyInterceptor(IdempotencyRepository idempotencyRepository){
        this.idempotencyRepository = idempotencyRepository;
    }

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception{

        if(!request.getRequestURI().equals("/pix-transfers")){
            return true;
        }

        String key = request.getHeader(HEADER_NAME);

        if(key == null || key.isBlank()){
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "X-Idempotency-Key is required");
            return false;
        }

        if(idempotencyRepository.exists(key)){
            response.sendError(HttpServletResponse.SC_CONFLICT, "X-Idempotency-Key is duplicate");
            return false;
        }

        return true;



    }

}
