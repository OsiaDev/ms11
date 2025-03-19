
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.infra.mci.errordetails.v._6;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the cl.bancochile.osb.ent.bch.infra.mci.errordetails.v._6 package. 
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

    private static final QName _Details_QNAME = new QName("http://osb.bancochile.cl/ent/bch/infra/mci/errorDetails/v/6", "details");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: cl.bancochile.osb.ent.bch.infra.mci.errordetails.v._6
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Details }
     * 
     * @return
     *     the new instance of {@link Details }
     */
    public Details createDetails() {
        return new Details();
    }

    /**
     * Create an instance of {@link ErrorList }
     * 
     * @return
     *     the new instance of {@link ErrorList }
     */
    public ErrorList createErrorList() {
        return new ErrorList();
    }

    /**
     * Create an instance of {@link Error }
     * 
     * @return
     *     the new instance of {@link Error }
     */
    public Error createError() {
        return new Error();
    }

    /**
     * Create an instance of {@link Location }
     * 
     * @return
     *     the new instance of {@link Location }
     */
    public Location createLocation() {
        return new Location();
    }

    /**
     * Create an instance of {@link Fault }
     * 
     * @return
     *     the new instance of {@link Fault }
     */
    public Fault createFault() {
        return new Fault();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Details }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link Details }{@code >}
     */
    @XmlElementDecl(namespace = "http://osb.bancochile.cl/ent/bch/infra/mci/errorDetails/v/6", name = "details")
    public JAXBElement<Details> createDetails(Details value) {
        return new JAXBElement<>(_Details_QNAME, Details.class, null, value);
    }

}
