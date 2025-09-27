package com.test.rag.rag.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.env.Environment;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;

public class ApiKeyAuthFilter extends OncePerRequestFilter  {
    private final String apiKeyHeaderName = "X-API-KEY";
    private final String configuredKey;

    public ApiKeyAuthFilter(String configuredKey) {
        this.configuredKey = configuredKey;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String provided = request.getHeader(apiKeyHeaderName);
        if (!StringUtils.hasText(configuredKey)) {
            filterChain.doFilter(request, response);
            return;
        }
        if (configuredKey.equals(provided)) {
            // Key is valid. Create an Authentication object and set it in the SecurityContext.
            // This tells Spring Security that the user is authenticated.
            Authentication authentication = new PreAuthenticatedAuthenticationToken(
                    "api-user",
                    null,
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_API_USER"))
            );
            SecurityContextHolder.getContext().setAuthentication(authentication);
        } else {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid API Key");
            return; // Stop the filter chain here.
        }
        filterChain.doFilter(request, response);
    }
}
