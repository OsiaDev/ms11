
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TxnStatus-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TxnStatus-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="QTXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TxnStatus-Full-Type", propOrder = {
    "qtxnid",
    "status",
    "authstat",
    "xref",
    "txnf"
})
public class TxnStatusFullType {

    @XmlElement(name = "QTXNID")
    protected String qtxnid;
    @XmlElement(name = "STATUS")
    protected String status;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "TXNF")
    protected String txnf;

    /**
     * Obtiene el valor de la propiedad qtxnid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQTXNID() {
        return qtxnid;
    }

    /**
     * Define el valor de la propiedad qtxnid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQTXNID(String value) {
        this.qtxnid = value;
    }

    /**
     * Obtiene el valor de la propiedad status.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSTATUS() {
        return status;
    }

    /**
     * Define el valor de la propiedad status.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSTATUS(String value) {
        this.status = value;
    }

    /**
     * Obtiene el valor de la propiedad authstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTAT() {
        return authstat;
    }

    /**
     * Define el valor de la propiedad authstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTAT(String value) {
        this.authstat = value;
    }

    /**
     * Obtiene el valor de la propiedad xref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXREF() {
        return xref;
    }

    /**
     * Define el valor de la propiedad xref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXREF(String value) {
        this.xref = value;
    }

    /**
     * Obtiene el valor de la propiedad txnf.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNF() {
        return txnf;
    }

    /**
     * Define el valor de la propiedad txnf.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNF(String value) {
        this.txnf = value;
    }

}
