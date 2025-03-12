
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.creditos.renovacioncredito.renovarcreditorq.mpi;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the cl.bancochile.osb.bch.neg.creditos.renovacioncredito.renovarcreditorq.mpi package. 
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

    private static final QName _RenovarCreditoRq_QNAME = new QName("http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/renovarCreditoRq/mpi", "renovarCreditoRq");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: cl.bancochile.osb.bch.neg.creditos.renovacioncredito.renovarcreditorq.mpi
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link RenovarCreditoRq }
     * 
     * @return
     *     the new instance of {@link RenovarCreditoRq }
     */
    public RenovarCreditoRq createRenovarCreditoRq() {
        return new RenovarCreditoRq();
    }

    /**
     * Create an instance of {@link Credito }
     * 
     * @return
     *     the new instance of {@link Credito }
     */
    public Credito createCredito() {
        return new Credito();
    }

    /**
     * Create an instance of {@link ComponenteCuota }
     * 
     * @return
     *     the new instance of {@link ComponenteCuota }
     */
    public ComponenteCuota createComponenteCuota() {
        return new ComponenteCuota();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RenovarCreditoRq }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link RenovarCreditoRq }{@code >}
     */
    @XmlElementDecl(namespace = "http://osb.bancochile.cl/bch/neg/creditos/renovacionCredito/renovarCreditoRq/mpi", name = "renovarCreditoRq")
    public JAXBElement<RenovarCreditoRq> createRenovarCreditoRq(RenovarCreditoRq value) {
        return new JAXBElement<>(_RenovarCreditoRq_QNAME, RenovarCreditoRq.class, null, value);
    }

}
