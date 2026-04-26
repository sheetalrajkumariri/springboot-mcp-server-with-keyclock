package dev.mcp.server.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@RestController
public class McpProtectedResourceController {

    @GetMapping("/.well-known/oauth-protected-resource")
    public Map<String, Object> protectedResourceMetadata(HttpServletRequest request) {
        String baseUrl = "http://localhost:8081";
        String keycloakRealm = "http://localhost:8080/realms/mcp-realm";

        return Map.of(
                "resource", baseUrl,
                "authorization_servers", List.of( keycloakRealm),
                "scopes_supported", List.of("openid", "email", "profile"),
                "bearer_methods_supported", List.of("header")
        );

    }
}