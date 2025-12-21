package com.example.erp.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.erp.utility.AuditContext;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;

@Component
public class AuditFilter implements Filter {

    @Autowired
    private JwtService jwtService;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        HttpServletRequest req = (HttpServletRequest) request;
        try {
            String token = req.getHeader("Authorization");
            if(token.startsWith("Bearer ")){
                token = token.substring(7);
            }
            String username = jwtService.extractUsername(token);
            AuditContext.setCurrentUser(username);
            chain.doFilter(request, response);
        } finally {
            AuditContext.clear(); // MUST
        }
    }
    
}
