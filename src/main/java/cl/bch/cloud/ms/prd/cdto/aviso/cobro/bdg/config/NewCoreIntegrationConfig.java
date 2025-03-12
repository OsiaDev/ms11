package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.config.EnableIntegration;

@Configuration
@EnableIntegration
@RequiredArgsConstructor
public class NewCoreIntegrationConfig {
    @Bean("queryOnlineCalcChannel")
    public DirectChannel queryOnlineCalcChannel() {
        return new DirectChannel();
    }

    @Bean("uploadClRolloverChannel")
    public DirectChannel uploadClRolloverChannel() {
        return new DirectChannel();
    }

    @Bean("queryTxnStatusChannel")
    public DirectChannel queryTxnStatusChannel() {
        return new DirectChannel();
    }

    @Bean("CoreReverseChannel")
    public DirectChannel coreReversarChannel() {
        return new DirectChannel();
    }

    @Bean("createGuaranteeClaimChannel")
    public DirectChannel createGuaranteeClaimChannel() {
        return new DirectChannel();
    }

    @Bean("queryTransactionStatChannel")
    public DirectChannel queryTransactionStatChannel() {
        return new DirectChannel();
    }

    @Bean("reverseBgTransactionChannel")
    public DirectChannel reverseBgTransactionChannel() {
        return new DirectChannel();
    }

    @Bean("renovarCreditoChannel")
    public  DirectChannel renovarCreditoChannel() {
        return new DirectChannel();
    }
    @Bean("reversarRenovacionChannel")
    public DirectChannel reversarRenovacionChannel() {
        return new DirectChannel();
    }
}
