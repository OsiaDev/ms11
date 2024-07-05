
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TxnId-PK-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TxnId-PK-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="TXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TxnId-PK-Type", propOrder = {
    "txnid"
})
public class TxnIdPKType {

    @XmlElement(name = "TXNID")
    protected String txnid;

    /**
     * Obtiene el valor de la propiedad txnid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNID() {
        return txnid;
    }

    /**
     * Define el valor de la propiedad txnid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNID(String value) {
        this.txnid = value;
    }

}
