
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TransactionStat-Query-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TransactionStat-Query-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="TXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TransactionStat-Query-IO-Type", propOrder = {
    "txnid",
    "txnstatus"
})
public class TransactionStatQueryIOType {

    @XmlElement(name = "TXNID")
    protected String txnid;
    @XmlElement(name = "TXNSTATUS")
    protected String txnstatus;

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

    /**
     * Obtiene el valor de la propiedad txnstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNSTATUS() {
        return txnstatus;
    }

    /**
     * Define el valor de la propiedad txnstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNSTATUS(String value) {
        this.txnstatus = value;
    }

}
