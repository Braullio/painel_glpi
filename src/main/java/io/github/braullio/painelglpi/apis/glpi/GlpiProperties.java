package io.github.braullio.painelglpi.apis.glpi;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "glpi")
class GlpiProperties {

    private String baseUrl;
    private String appToken;
    private String userToken;
}
