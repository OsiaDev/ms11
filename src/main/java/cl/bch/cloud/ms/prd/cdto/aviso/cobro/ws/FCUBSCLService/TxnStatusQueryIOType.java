
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TxnStatus-Query-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TxnStatus-Query-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="QTXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TxnStatus-Query-IO-Type", propOrder = {
    "qtxnid",
    "xref"
})
public class TxnStatusQueryIOType {

    @XmlElement(name = "QTXNID")
    protected String qtxnid;
    @XmlElement(name = "XREF")
    protected String xref;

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

}
