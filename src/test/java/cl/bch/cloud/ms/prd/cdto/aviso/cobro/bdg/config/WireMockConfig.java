package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config;

import com.github.tomakehurst.wiremock.WireMockServer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WireMockConfig {
    @Bean(initMethod = "start", destroyMethod = "stop")
    public WireMockServer mockService() {
        return new WireMockServer(9000);
    }
}
