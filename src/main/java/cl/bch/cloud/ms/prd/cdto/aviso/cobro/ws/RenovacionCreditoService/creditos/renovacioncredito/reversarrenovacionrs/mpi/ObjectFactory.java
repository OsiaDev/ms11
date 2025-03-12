
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrs.mpi;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the cl.bancochile.osb.bch.neg.creditos.renovacioncredito.reversarrenovacionrs.mpi package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _ReversarRenovacionRs_QNAME = new QName("http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/reversarRenovacionRs/mpi", "reversarRenovacionRs");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: cl.bancochile.osb.bch.neg.creditos.renovacioncredito.reversarrenovacionrs.mpi
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ReversarRenovacionRs }
     * 
     * @return
     *     the new instance of {@link ReversarRenovacionRs }
     */
    public ReversarRenovacionRs createReversarRenovacionRs() {
        return new ReversarRenovacionRs();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ReversarRenovacionRs }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ReversarRenovacionRs }{@code >}
     */
    @XmlElementDecl(namespace = "http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/reversarRenovacionRs/mpi", name = "reversarRenovacionRs")
    public JAXBElement<ReversarRenovacionRs> createReversarRenovacionRs(ReversarRenovacionRs value) {
        return new JAXBElement<>(_ReversarRenovacionRs_QNAME, ReversarRenovacionRs.class, null, value);
    }

}
