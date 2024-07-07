package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.interceptors;

import org.springframework.ws.client.support.interceptor.ClientInterceptorAdapter;
import org.springframework.ws.context.MessageContext;
import org.springframework.ws.soap.SoapMessage;

public class SoapActionInterceptor extends ClientInterceptorAdapter {
    private final String soapAction;

    public SoapActionInterceptor(String soapAction) {
        this.soapAction = soapAction;
    }

    @Override
    public boolean handleRequest(MessageContext messageContext) {
        SoapMessage soapMessage = (SoapMessage) messageContext.getRequest();
        soapMessage.setSoapAction(soapAction);
        return true;
    }
}
