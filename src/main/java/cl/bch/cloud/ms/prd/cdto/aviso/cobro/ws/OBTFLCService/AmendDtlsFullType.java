
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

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
 * <p>Clase Java para AmendDtls-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="AmendDtls-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTRCT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Amnd-Mst" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="AMNDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTERPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LATEST_SHIPMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CONTRACT_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LOCAL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "AmendDtls-Full-Type", propOrder = {
    "contrctrefno",
    "amndMst"
})
public class AmendDtlsFullType {

    @XmlElement(name = "CONTRCT_REF_NO")
    protected String contrctrefno;
    @XmlElement(name = "Amnd-Mst")
    protected List<AmendDtlsFullType.AmndMst> amndMst;

    /**
     * Obtiene el valor de la propiedad contrctrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRCTREFNO() {
        return contrctrefno;
    }

    /**
     * Define el valor de la propiedad contrctrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRCTREFNO(String value) {
        this.contrctrefno = value;
    }

    /**
     * Gets the value of the amndMst property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the amndMst property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAmndMst().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AmendDtlsFullType.AmndMst }
     * 
     * 
     * @return
     *     The value of the amndMst property.
     */
    public List<AmendDtlsFullType.AmndMst> getAmndMst() {
        if (amndMst == null) {
            amndMst = new ArrayList<>();
        }
        return this.amndMst;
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
     *         <element name="AMNDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONTRACT_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONTRACT_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTERPARTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="ISSUE_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LATEST_SHIPMENT_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERSION_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CONTRACT_AMT_LCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LOCAL_CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "amndno",
        "contractamt",
        "contractccy",
        "contractrefno",
        "counterparty",
        "expirydate",
        "issuedate",
        "latestshipmentdate",
        "status",
        "versionno",
        "contractamtlcy",
        "localccy"
    })
    public static class AmndMst {

        @XmlElement(name = "AMNDNO")
        protected BigDecimal amndno;
        @XmlElement(name = "CONTRACT_AMT")
        protected BigDecimal contractamt;
        @XmlElement(name = "CONTRACT_CCY")
        protected String contractccy;
        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "COUNTERPARTY")
        protected String counterparty;
        @XmlElement(name = "EXPIRY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar expirydate;
        @XmlElement(name = "ISSUE_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar issuedate;
        @XmlElement(name = "LATEST_SHIPMENT_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar latestshipmentdate;
        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "VERSION_NO")
        protected BigDecimal versionno;
        @XmlElement(name = "CONTRACT_AMT_LCY")
        protected BigDecimal contractamtlcy;
        @XmlElement(name = "LOCAL_CCY")
        protected String localccy;

        /**
         * Obtiene el valor de la propiedad amndno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMNDNO() {
            return amndno;
        }

        /**
         * Define el valor de la propiedad amndno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMNDNO(BigDecimal value) {
            this.amndno = value;
        }

        /**
         * Obtiene el valor de la propiedad contractamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONTRACTAMT() {
            return contractamt;
        }

        /**
         * Define el valor de la propiedad contractamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONTRACTAMT(BigDecimal value) {
            this.contractamt = value;
        }

        /**
         * Obtiene el valor de la propiedad contractccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTCCY() {
            return contractccy;
        }

        /**
         * Define el valor de la propiedad contractccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTCCY(String value) {
            this.contractccy = value;
        }

        /**
         * Obtiene el valor de la propiedad contractrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTREFNO() {
            return contractrefno;
        }

        /**
         * Define el valor de la propiedad contractrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTREFNO(String value) {
            this.contractrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad counterparty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTERPARTY() {
            return counterparty;
        }

        /**
         * Define el valor de la propiedad counterparty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTERPARTY(String value) {
            this.counterparty = value;
        }

        /**
         * Obtiene el valor de la propiedad expirydate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEXPIRYDATE() {
            return expirydate;
        }

        /**
         * Define el valor de la propiedad expirydate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEXPIRYDATE(XMLGregorianCalendar value) {
            this.expirydate = value;
        }

        /**
         * Obtiene el valor de la propiedad issuedate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getISSUEDATE() {
            return issuedate;
        }

        /**
         * Define el valor de la propiedad issuedate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setISSUEDATE(XMLGregorianCalendar value) {
            this.issuedate = value;
        }

        /**
         * Obtiene el valor de la propiedad latestshipmentdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLATESTSHIPMENTDATE() {
            return latestshipmentdate;
        }

        /**
         * Define el valor de la propiedad latestshipmentdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLATESTSHIPMENTDATE(XMLGregorianCalendar value) {
            this.latestshipmentdate = value;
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
         * Obtiene el valor de la propiedad versionno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVERSIONNO() {
            return versionno;
        }

        /**
         * Define el valor de la propiedad versionno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVERSIONNO(BigDecimal value) {
            this.versionno = value;
        }

        /**
         * Obtiene el valor de la propiedad contractamtlcy.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONTRACTAMTLCY() {
            return contractamtlcy;
        }

        /**
         * Define el valor de la propiedad contractamtlcy.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONTRACTAMTLCY(BigDecimal value) {
            this.contractamtlcy = value;
        }

        /**
         * Obtiene el valor de la propiedad localccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLOCALCCY() {
            return localccy;
        }

        /**
         * Define el valor de la propiedad localccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLOCALCCY(String value) {
            this.localccy = value;
        }

    }

}
