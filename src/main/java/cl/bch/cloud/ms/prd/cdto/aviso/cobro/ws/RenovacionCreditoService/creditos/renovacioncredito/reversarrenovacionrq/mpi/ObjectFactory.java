
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.reversarrenovacionrq.mpi;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the cl.bancochile.osb.bch.neg.creditos.renovacioncredito.reversarrenovacionrq.mpi package. 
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

    private static final QName _ReversarRenovacionRq_QNAME = new QName("http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/reversarRenovacionRq/mpi", "reversarRenovacionRq");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: cl.bancochile.osb.bch.neg.creditos.renovacioncredito.reversarrenovacionrq.mpi
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ReversarRenovacionRq }
     * 
     * @return
     *     the new instance of {@link ReversarRenovacionRq }
     */
    public ReversarRenovacionRq createReversarRenovacionRq() {
        return new ReversarRenovacionRq();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ReversarRenovacionRq }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ReversarRenovacionRq }{@code >}
     */
    @XmlElementDecl(namespace = "http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/reversarRenovacionRq/mpi", name = "reversarRenovacionRq")
    public JAXBElement<ReversarRenovacionRq> createReversarRenovacionRq(ReversarRenovacionRq value) {
        return new JAXBElement<>(_ReversarRenovacionRq_QNAME, ReversarRenovacionRq.class, null, value);
    }

}
