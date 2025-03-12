package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.config;

import org.apache.http.*;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.protocol.HttpContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.ws.MarshallingWebServiceOutboundGateway;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.WebServiceMessageFactory;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.client.support.interceptor.ClientInterceptor;
import org.springframework.ws.soap.SoapVersion;
import org.springframework.ws.soap.saaj.SaajSoapMessageFactory;
import org.springframework.ws.transport.WebServiceMessageSender;
import org.springframework.ws.transport.http.HttpComponentsMessageSender;

import java.io.IOException;
import java.net.URI;

@Configuration
public class CoreSoapClientConfiguration {
    private static final String MARSHALLER_CORE = "marshallerCore";
    private static final Logger LOGGER = LoggerFactory.getLogger(CoreSoapClientConfiguration.class);
    private final Environment env;

    @Value("${properties.flujo14.config.url}")
    private String urlFlujo14;

    @Value("${properties.soap.config.timeout}")
    private Integer timeout;

    public CoreSoapClientConfiguration(Environment env) {
        this.env = env;
    }

    @Bean
    public WebServiceTemplate webServiceTemplate() {
        return new WebServiceTemplate();
    }

    @Bean("marshallerCore")
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setPackagesToScan(
                "cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws"
        );
        return marshaller;
    }

    @Bean(name = "messageFactoryCore")
    public WebServiceMessageFactory messageFactoryCore() {
        SaajSoapMessageFactory messageFactory = new SaajSoapMessageFactory();
        messageFactory.setSoapVersion(SoapVersion.SOAP_11);
        return messageFactory;
    }

    @Bean("webServiceTemplateCore")
    public WebServiceTemplate webServiceTemplateOut(
            @Qualifier("messageSender") WebServiceMessageSender messageSender,
            @Qualifier("messageFactoryCore") WebServiceMessageFactory messageFactoryCore,
            Jaxb2Marshaller marshallerCore) {
        var wstCore = new WebServiceTemplate();
        wstCore.setInterceptors(new ClientInterceptor[]{});
        wstCore.setMessageFactory(messageFactoryCore);
        wstCore.setMarshaller(marshallerCore);
        wstCore.setUnmarshaller(marshallerCore);
        wstCore.setMessageSender(messageSender);
        return wstCore;
    }

    @Bean("messageSender")
    public WebServiceMessageSender messageSender() {
        HttpComponentsMessageSender sender = new HttpComponentsMessageSender();
        sender.setHttpClient(builderSender().build());
        return sender;
    }

    @Bean
    public HttpClientBuilder builderSender() {
        HttpClientBuilder builder = HttpClientBuilder.create();
        builder.addInterceptorFirst(new HttpComponentsMessageSender.RemoveSoapHeadersInterceptor());
        builder.setDefaultRequestConfig(RequestConfig.custom()
                .setConnectTimeout(timeout * 1000)
                .setSocketTimeout(timeout * 1000).build());

        builder.addInterceptorFirst(new HttpRequestInterceptor() {
            @Override
            public void process(HttpRequest request, HttpContext context) throws HttpException, IOException {
                HttpClientContext httpClientContext = HttpClientContext.adapt(context);
                HttpHost targetHost = httpClientContext.getTargetHost();
                URI urlFinal = URI.create(request.getRequestLine().getUri());
                String target = "";
                if (targetHost.getPort() != -1) {
                    target = ":" + targetHost.getPort();
                }
                if (LOGGER.isInfoEnabled() || LOGGER.isDebugEnabled()) {
                    LOGGER.info("URL: {}://{}{}{}",
                            targetHost.getSchemeName(),
                            targetHost.getHostName(),
                            target, urlFinal.getRawPath());
                }
            }
        });
        builder.addInterceptorLast(new HttpResponseInterceptor() {
            @Override
            public void process(HttpResponse response, HttpContext context) throws HttpException, IOException {
                if (HttpStatus.SC_ACCEPTED == response.getStatusLine().getStatusCode()) {
                    response.setStatusCode(HttpStatus.SC_OK);
                }
            }
        });
        return builder;
    }

    @Bean(name = "webServiceOutboundGatewayQueryOnlineCalc")
    @ServiceActivator(inputChannel = "queryOnlineCalcChannel")
    public MarshallingWebServiceOutboundGateway webServiceOutboundGatewayQueryOnlineCalc(
            @Qualifier(MARSHALLER_CORE) Jaxb2Marshaller marshallerCore
    ) {
        return new MarshallingWebServiceOutboundGateway(
                this.urlFlujo14,
                marshallerCore);
    }

    @Bean(name = "webServiceOutboundGatewayUploadRollover")
    @ServiceActivator(inputChannel = "uploadClRolloverChannel")
    public MarshallingWebServiceOutboundGateway webServiceOutboundGatewayUploadRollover(
            @Qualifier(MARSHALLER_CORE) Jaxb2Marshaller marshaller
    ) {
        return new MarshallingWebServiceOutboundGateway(
                this.urlFlujo14,
                marshaller
        );
    }

    @Bean(name = "webServiceOutboundGatewayQueryTxnStatus")
    @ServiceActivator(inputChannel = "queryTxnStatusChannel")
    public MarshallingWebServiceOutboundGateway webServiceOutboundGatewayQueryTxnStatus(
            @Qualifier(MARSHALLER_CORE) Jaxb2Marshaller marshaller
    ) {
        return new MarshallingWebServiceOutboundGateway(
                this.urlFlujo14,
                marshaller
        );
    }

    @Bean(name = "webServiceOutboundGatewayReverse")
    @ServiceActivator(inputChannel = "CoreReverseChannel")
    public MarshallingWebServiceOutboundGateway webServiceOutboundGatewayReverse(
            @Qualifier(MARSHALLER_CORE) Jaxb2Marshaller marshaller
    ) {
        return new MarshallingWebServiceOutboundGateway(
                this.urlFlujo14,
                marshaller
        );
    }

    @Bean(name = "webServiceOutboundGatewayCreateGuaranteeClaim")
    @ServiceActivator(inputChannel = "createGuaranteeClaimChannel")
    public MarshallingWebServiceOutboundGateway webServiceOutboundGatewayCreateGuaranteeClaim(
            @Qualifier(MARSHALLER_CORE) Jaxb2Marshaller marshaller
    ) {
        return new MarshallingWebServiceOutboundGateway(
                env.getProperty("properties.soap.service.OBTFL.url"),
                marshaller
        );
    }

    @Bean(name = "webServiceOutboundGatewayQueryTransactionStat")
    @ServiceActivator(inputChannel = "queryTransactionStatChannel")
    public MarshallingWebServiceOutboundGateway webServiceOutboundGatewayQueryTransactionStat(
            @Qualifier(MARSHALLER_CORE) Jaxb2Marshaller marshaller
    ) {
        return new MarshallingWebServiceOutboundGateway(
                env.getProperty("properties.soap.service.OBTFL.url"),
                marshaller
        );
    }

    @Bean(name = "webServiceOutboundGatewayReverseBGTransaction")
    @ServiceActivator(inputChannel = "reverseBgTransactionChannel")
    public MarshallingWebServiceOutboundGateway webServiceOutboundGatewayReverseBGTransaction(
            @Qualifier(MARSHALLER_CORE) Jaxb2Marshaller marshaller
    ) {
        return new MarshallingWebServiceOutboundGateway(
                env.getProperty("properties.soap.service.OBTFL.url"),
                marshaller
        );
    }

    @Bean(name = "webServiceOutboundGatewayRenovarCredito")
    @ServiceActivator(inputChannel = "renovarCreditoChannel")
    public MarshallingWebServiceOutboundGateway webServiceOutboundGatewayRenovarCredito(
            @Qualifier(MARSHALLER_CORE) Jaxb2Marshaller marshaller
    ) {
        return new MarshallingWebServiceOutboundGateway(
                env.getProperty("properties.soap.service.RenovacionCredito.url"),
                marshaller
        );
    }

    @Bean(name = "webServiceOutboundGatewayReversarRenovacion")
    @ServiceActivator(inputChannel = "reversarRenovacionChannel")
    public MarshallingWebServiceOutboundGateway webServiceOutboundGatewayReversarRenovacion(
            @Qualifier(MARSHALLER_CORE) Jaxb2Marshaller marshaller
    ) {
        return new MarshallingWebServiceOutboundGateway(
                env.getProperty("properties.soap.service.RenovacionCredito.url"),
                marshaller
        );
    }

}
