package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan({
        "cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.controllers",
        "cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services",
        "cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services.impl",
        "cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos",
        "cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws",
        "cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils",
})
public class TestConfiguration {
}
