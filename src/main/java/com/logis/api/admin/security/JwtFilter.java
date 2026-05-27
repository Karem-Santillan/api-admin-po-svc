package com.logis.api.admin.security;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.logis.api.admin.exception.LogContext;
import com.logis.api.admin.exception.StructuredLogger;
import io.jsonwebtoken.Claims;
import jakarta.annotation.Nonnull;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Log4j2
@Component
public class JwtFilter extends OncePerRequestFilter {
    private final JwtUtils jwtUtils;
    private final ObjectMapper objMapper;

    public JwtFilter(JwtUtils jwtUtils, ObjectMapper objMapper) {
        this.jwtUtils = jwtUtils;
        this.objMapper = objMapper;
    }
    /**
     *
     * @param request
     * @param response
     * @param filterChain
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doFilterInternal(@Nonnull HttpServletRequest request,
                                    @Nonnull HttpServletResponse response,
                                    @Nonnull FilterChain filterChain) throws ServletException, IOException {
        LogContext.init(null);
        long start = System.currentTimeMillis();
        try {
            String token = jwtUtils.resolveToken(request);

            if(token != null){
                Claims claims = jwtUtils.resolveClaims(token);
                Authentication auth = new UsernamePasswordAuthenticationToken(
                        claims.getSubject(),
                        null,
                        List.of()
                );
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
            filterChain.doFilter(request, response);
        } catch (Exception ex) {
            SecurityContextHolder.clearContext();
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            Map<String, Object> error = Map.of(
                    "status", false,
                    "message", "Token no válido. Verifique su token.",
                    "codeApi", 401
            );
            StructuredLogger.error("Token no válido. Verifique su token.", ex);
            objMapper.writeValue(response.getWriter(), error);
        }
    }

}
