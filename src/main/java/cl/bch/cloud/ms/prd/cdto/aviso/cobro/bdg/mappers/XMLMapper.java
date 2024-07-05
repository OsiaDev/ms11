package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.mappers;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import java.io.StringWriter;

public class XMLMapper {
    public static void logResponseAsXml(Object response) {
        try {
            JAXBContext context = JAXBContext.newInstance(response.getClass());
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
            StringWriter sw = new StringWriter();
            marshaller.marshal(response, sw);
            String xmlString = sw.toString();
            System.out.println("Response: " + xmlString);
        } catch (JAXBException e) {
            e.printStackTrace();
        }
    }
}
