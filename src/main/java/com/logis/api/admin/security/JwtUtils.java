package com.logis.api.admin.security;

import com.logis.api.admin.exception.LogContext;
import io.jsonwebtoken.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.CredentialsExpiredException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
@Log4j2

public class JwtUtils {

    @Value("${api.secret.key}")
    private String keyJWT;
    private final String TOKEN_HEADER = "Authorization";
    private final String TOKEN_PREFIX = "Bearer ";

    /**
     * Analisis de información de Token
     *
     * @param token
     * @return Obtener información guardada en Token
     */
    private Claims parseJwtClaims(String token) {
        return Jwts.parser().setSigningKey(keyJWT).parseClaimsJws(token).getBody();
    }

    /**
     * Validación de funcionalidad de Token
     * @param req Información de Token
     * @return Validación de funcionalidad de Token
     */
    public Claims resolveClaims(String token) throws AuthenticationException {
        long start = System.currentTimeMillis();
        try {
            return parseJwtClaims(token);
        } catch (ExpiredJwtException ex) {
            logAndReturn(start, "Token Expirado");
            throw new CredentialsExpiredException("El token ha expirado", ex);
        } catch (SignatureException ex) {
            logAndReturn(start, "Firma del token inválida");
            throw new BadCredentialsException("Firma del token inválida");
        } catch (MalformedJwtException ex) {
            logAndReturn(start, "Token mal formado");
            throw new BadCredentialsException("Token mal formado", ex);
        } catch (Exception ex) {
            logAndReturn(start, "Error procesando el token JWT: " + ex.getMessage());
            throw new AuthenticationServiceException("Error interno al procesar el token");
        }
    }
    private void logAndReturn(long startService, String error) {
        long duration = System.currentTimeMillis() - startService;
        LogContext.addService("JWT-" + error, "JAVA", duration);
    }


    /**
     * Validacion de Autentificación
     * @param request Información encriptada en Tokeb
     * @return Validación de Token en Autentificación
     */
    public String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader(TOKEN_HEADER);
        if (bearerToken != null && bearerToken.startsWith(TOKEN_PREFIX)) {
            String token = bearerToken.substring(TOKEN_PREFIX.length()).trim();
            if (!token.isEmpty()) {
                return token;
            }
        }
        return null;
    }

    /**
     * @param claims
     * @return
     * @throws AuthenticationException
     */
    public boolean validateClaims(Claims claims) throws AuthenticationException {
        Date expiration = claims.getExpiration();
        return expiration != null && expiration.after(new Date());
    }


}
