package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.interceptors;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.soap.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.WebServiceMessage;
import org.springframework.ws.client.WebServiceClientException;
import org.springframework.ws.client.support.interceptor.ClientInterceptor;
import org.springframework.ws.context.MessageContext;
import org.springframework.ws.soap.saaj.SaajSoapMessage;
import org.w3c.dom.NodeList;

import javax.xml.transform.Source;

public class SoapCallInterceptor implements ClientInterceptor {

	static final Logger logger = LoggerFactory.getLogger(SoapCallInterceptor.class);
	
	
	@Override
	public boolean handleRequest(MessageContext messageContext) throws WebServiceClientException {

		return true;
	}

	@Override
	public boolean handleResponse(MessageContext messageContext) throws WebServiceClientException {

		return true;
	}

	@Override
	public boolean handleFault(MessageContext messageContext) throws WebServiceClientException {
		WebServiceMessage message = messageContext.getResponse();
		SaajSoapMessage saajSoapMessage = (SaajSoapMessage) message;
		SOAPMessage soapMessage = saajSoapMessage.getSaajMessage();
		SOAPPart soapPart = soapMessage.getSOAPPart();
		String messageException = "internal server error";
        SOAPEnvelope soapEnvelope = null;
		SOAPBody soapBody = null;
		try {
			soapEnvelope = soapPart.getEnvelope();
			soapBody = soapEnvelope.getBody();
		} catch (SOAPException e) {
			throw new RuntimeException(e);
		}
        SOAPFault soapFault = soapBody.getFault();
        messageException = soapFault.getFaultString();
        Detail det = soapFault.getDetail();
        if(det !=null) {
            NodeList nodos = det.getElementsByTagNameNS(
                    "http://osb.bancochile.cl/ent/bch/infra/mci/errorDetails/v/6",
                    "details");
        }
        throw new RuntimeException(messageException);
	}

	@Override
	public void afterCompletion(MessageContext messageContext, Exception ex) throws WebServiceClientException {
		// No es necesaria su implementacion
	}

	private <T> T parseObject(
			Source origin,
			Class<T> clazz)
			throws JAXBException {
		final JAXBContext context = JAXBContext.newInstance(clazz);
		final Unmarshaller unmarshaller = context.createUnmarshaller();
		JAXBElement<T> jaxbElement = unmarshaller.unmarshal(origin, clazz);
		return jaxbElement.getValue();
	}
}