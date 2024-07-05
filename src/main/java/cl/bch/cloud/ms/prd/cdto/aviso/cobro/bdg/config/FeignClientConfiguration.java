package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config;

import cl.bch.cloud.ms.core.creditos.configs.FlujoVentaCustomErrorDecoder;
import cl.bch.cloud.ms.core.creditos.repositories.IFlujoVentaPostVentaFeignClient;
import feign.codec.ErrorDecoder;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@EnableFeignClients(
        clients = { IFlujoVentaPostVentaFeignClient.class })
@Configuration
public class FeignClientConfiguration {
    @Bean
    public ErrorDecoder errorDecoder() {
        return new FlujoVentaCustomErrorDecoder();
    }
}
