package lapr4.shodrone.api.config;

import lapr4.shodrone.api.controller.AuthResource.AuthInfo;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Mapeamento de tokens para AuthInfo (que inclui UserSession).
 */
@Configuration
public class TokenStoreConfig {
    @Bean
    public Map<String, AuthInfo> tokenStore() {
        return new ConcurrentHashMap<>();
    }
}
