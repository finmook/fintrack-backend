package com.nif.fintrack.interceptor;

import com.nif.fintrack.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {
    private JwtUtil jwtUtil;
    public AuthInterceptor(JwtUtil jwtUtil){
        this.jwtUtil=jwtUtil;
    }

    public boolean preHandle(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,@NonNull Object hanler) throws Exception{
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String authHeader=request.getHeader("Authorization");
        if(authHeader==null||!authHeader.startsWith("Bearer ")){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Unauthorized Header");
        }
        String token = authHeader.substring(7);
        if(jwtUtil.isTokenExpired(token)){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Unauthorized token expired");
        }
        if(!jwtUtil.isTokenValid(token)){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Unauthorized token invalid");
        }
        String email = jwtUtil.getEmailFromToken(token);
        if(email==null){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Unauthorized email");
        }
        request.setAttribute("email",email);
        return true;
    }
}
