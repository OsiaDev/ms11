
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.RenovacionCreditoService.neg.mci.cabeceraservicios.v._4;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;

import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the cl.bancochile.osb.ent.bch.neg.mci.cabeceraservicios.v._4 package. 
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

    private static final QName _HeaderRequest_QNAME = new QName("http://osb.bancochile.cl/ent/bch/neg/mci/cabeceraServicios/v/4", "headerRequest");
    private static final QName _HeaderResponse_QNAME = new QName("http://osb.bancochile.cl/ent/bch/neg/mci/cabeceraServicios/v/4", "headerResponse");
    private static final QName _DatosTransaccionPrioridad_QNAME = new QName("http://osb.bancochile.cl/ent/bch/neg/mci/cabeceraServicios/v/4", "prioridad");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: cl.bancochile.osb.ent.bch.neg.mci.cabeceraservicios.v._4
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link HeaderRequest }
     * 
     * @return
     *     the new instance of {@link HeaderRequest }
     */
    public HeaderRequest createHeaderRequest() {
        return new HeaderRequest();
    }

    /**
     * Create an instance of {@link HeaderResponse }
     * 
     * @return
     *     the new instance of {@link HeaderResponse }
     */
    public HeaderResponse createHeaderResponse() {
        return new HeaderResponse();
    }

    /**
     * Create an instance of {@link DatosTransaccion }
     * 
     * @return
     *     the new instance of {@link DatosTransaccion }
     */
    public DatosTransaccion createDatosTransaccion() {
        return new DatosTransaccion();
    }

    /**
     * Create an instance of {@link EnvelopedRqHeaderType }
     * 
     * @return
     *     the new instance of {@link EnvelopedRqHeaderType }
     */
    public EnvelopedRqHeaderType createEnvelopedRqHeaderType() {
        return new EnvelopedRqHeaderType();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link HeaderRequest }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link HeaderRequest }{@code >}
     */
    @XmlElementDecl(namespace = "http://osb.bancochile.cl/ent/bch/neg/mci/cabeceraServicios/v/4", name = "headerRequest")
    public JAXBElement<HeaderRequest> createHeaderRequest(HeaderRequest value) {
        return new JAXBElement<>(_HeaderRequest_QNAME, HeaderRequest.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link HeaderResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link HeaderResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://osb.bancochile.cl/ent/bch/neg/mci/cabeceraServicios/v/4", name = "headerResponse")
    public JAXBElement<HeaderResponse> createHeaderResponse(HeaderResponse value) {
        return new JAXBElement<>(_HeaderResponse_QNAME, HeaderResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link String }{@code >}
     */
    @XmlElementDecl(namespace = "http://osb.bancochile.cl/ent/bch/neg/mci/cabeceraServicios/v/4", name = "prioridad", scope = DatosTransaccion.class)
    public JAXBElement<String> createDatosTransaccionPrioridad(String value) {
        return new JAXBElement<>(_DatosTransaccionPrioridad_QNAME, String.class, DatosTransaccion.class, value);
    }

}
