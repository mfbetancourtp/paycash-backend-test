package co.com.paycash.itemservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import co.com.paycash.itemservice.exception.UnauthorizedException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AdminAuthInterceptor implements HandlerInterceptor {

    private static final String ADMIN_KEY_HEADER = "X-Admin-Key";

    @Value("${app.admin.api-key}")
    private String adminApiKey;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String providedKey = request.getHeader(ADMIN_KEY_HEADER);
        if (adminApiKey == null || adminApiKey.isBlank() || !adminApiKey.equals(providedKey)) {
            throw new UnauthorizedException("Header '%s' inválido o ausente".formatted(ADMIN_KEY_HEADER));
        }
        return true;
    }
}
