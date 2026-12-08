package team._4.Studio.share;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.UUID;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebAccess implements WebMvcConfigurer {
    private final ProviderService providers;

    private final ApiAccess apiAccess;

    public WebAccess(ProviderService providers, ApiAccess apiAccess) {
        this.providers = providers;
        this.apiAccess = apiAccess;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(apiAccess).addPathPatterns("/api/**");
        registry.addInterceptor(new HandlerInterceptor() {
            @Override
            public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                                     Object handler) throws Exception {
                var session = request.getSession(false);
                String path = request.getServletPath();
                if (path.startsWith("/provider/")
                        && !path.equals("/provider/login") && !path.equals("/provider/signup")) {
                    if (session == null || !(session.getAttribute("providerId") instanceof Long id)
                            || providers.getProviderById(id)
                                    .filter(provider -> Boolean.TRUE.equals(provider.getIsActive())).isEmpty()) {
                        response.sendRedirect("/provider/login");
                        return false;
                    }
                }
                if ("POST".equals(request.getMethod())) {
                    if (!validToken(request, request.getParameter("formToken"))) {
                        response.sendError(403, "Reload the form and try again.");
                        return false;
                    }
                }
                return true;
            }
        }).excludePathPatterns("/api/**", "/css/**", "/images/**", "/error");
    }
    static boolean validToken(HttpServletRequest request, String submitted) {
        var session = request.getSession(false);
        String expected = session == null ? null : (String) session.getAttribute("formToken");
        return expected != null && submitted != null && MessageDigest.isEqual(
                expected.getBytes(StandardCharsets.UTF_8), submitted.getBytes(StandardCharsets.UTF_8));
    }

}

@ControllerAdvice(annotations = org.springframework.stereotype.Controller.class)
class FormModel {
    @ModelAttribute("formToken")
    String formToken(HttpServletRequest request) {
        var session = request.getSession();
        synchronized (session) {
            if (session.getAttribute("formToken") == null) {
                session.setAttribute("formToken", UUID.randomUUID().toString());
            }
            return (String) session.getAttribute("formToken");
        }
    }
}
