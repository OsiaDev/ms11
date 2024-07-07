
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TxnExtsysDtls-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TxnExtsysDtls-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="KEYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Extsys-Ws-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EXTWSRESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="USERREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TxnExtsysDtls-Full-Type", propOrder = {
    "keyid",
    "extsysWsDetails"
})
public class TxnExtsysDtlsFullType {

    @XmlElement(name = "KEYID")
    protected String keyid;
    @XmlElement(name = "Extsys-Ws-Details")
    protected List<TxnExtsysDtlsFullType.ExtsysWsDetails> extsysWsDetails;

    /**
     * Obtiene el valor de la propiedad keyid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getKEYID() {
        return keyid;
    }

    /**
     * Define el valor de la propiedad keyid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setKEYID(String value) {
        this.keyid = value;
    }

    /**
     * Gets the value of the extsysWsDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the extsysWsDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getExtsysWsDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnExtsysDtlsFullType.ExtsysWsDetails }
     * 
     * 
     * @return
     *     The value of the extsysWsDetails property.
     */
    public List<TxnExtsysDtlsFullType.ExtsysWsDetails> getExtsysWsDetails() {
        if (extsysWsDetails == null) {
            extsysWsDetails = new ArrayList<>();
        }
        return this.extsysWsDetails;
    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>{@code
     * <complexType>
     *   <complexContent>
     *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       <sequence>
     *         <element name="EXTWSRESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="USERREMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       </sequence>
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "extwsresp",
        "userremarks"
    })
    public static class ExtsysWsDetails {

        @XmlElement(name = "EXTWSRESP")
        protected String extwsresp;
        @XmlElement(name = "USERREMARKS")
        protected String userremarks;

        /**
         * Obtiene el valor de la propiedad extwsresp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEXTWSRESP() {
            return extwsresp;
        }

        /**
         * Define el valor de la propiedad extwsresp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEXTWSRESP(String value) {
            this.extwsresp = value;
        }

        /**
         * Obtiene el valor de la propiedad userremarks.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUSERREMARKS() {
            return userremarks;
        }

        /**
         * Define el valor de la propiedad userremarks.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUSERREMARKS(String value) {
            this.userremarks = value;
        }

    }

}
