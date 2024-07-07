
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TxnSecurityDtls-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TxnSecurityDtls-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ACCOUNT_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Cont-Status-Movement" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STATCHNGDON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="SEC_REFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOANSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "TxnSecurityDtls-Full-Type", propOrder = {
    "accountnumber",
    "contStatusMovement"
})
public class TxnSecurityDtlsFullType {

    @XmlElement(name = "ACCOUNT_NUMBER")
    protected String accountnumber;
    @XmlElement(name = "Cont-Status-Movement")
    protected List<TxnSecurityDtlsFullType.ContStatusMovement> contStatusMovement;

    /**
     * Obtiene el valor de la propiedad accountnumber.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCOUNTNUMBER() {
        return accountnumber;
    }

    /**
     * Define el valor de la propiedad accountnumber.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCOUNTNUMBER(String value) {
        this.accountnumber = value;
    }

    /**
     * Gets the value of the contStatusMovement property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the contStatusMovement property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getContStatusMovement().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TxnSecurityDtlsFullType.ContStatusMovement }
     * 
     * 
     * @return
     *     The value of the contStatusMovement property.
     */
    public List<TxnSecurityDtlsFullType.ContStatusMovement> getContStatusMovement() {
        if (contStatusMovement == null) {
            contStatusMovement = new ArrayList<>();
        }
        return this.contStatusMovement;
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
     *         <element name="STATCHNGDON" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="SEC_REFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOANSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "statchngdon",
        "secrefno",
        "eventseqno",
        "loanstatus"
    })
    public static class ContStatusMovement {

        @XmlElement(name = "STATCHNGDON")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar statchngdon;
        @XmlElement(name = "SEC_REFNO")
        protected String secrefno;
        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "LOANSTATUS")
        protected String loanstatus;

        /**
         * Obtiene el valor de la propiedad statchngdon.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSTATCHNGDON() {
            return statchngdon;
        }

        /**
         * Define el valor de la propiedad statchngdon.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSTATCHNGDON(XMLGregorianCalendar value) {
            this.statchngdon = value;
        }

        /**
         * Obtiene el valor de la propiedad secrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSECREFNO() {
            return secrefno;
        }

        /**
         * Define el valor de la propiedad secrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSECREFNO(String value) {
            this.secrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad eventseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTSEQNO() {
            return eventseqno;
        }

        /**
         * Define el valor de la propiedad eventseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTSEQNO(BigDecimal value) {
            this.eventseqno = value;
        }

        /**
         * Obtiene el valor de la propiedad loanstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOANSTATUS() {
            return loanstatus;
        }

        /**
         * Define el valor de la propiedad loanstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOANSTATUS(String value) {
            this.loanstatus = value;
        }

    }

}
