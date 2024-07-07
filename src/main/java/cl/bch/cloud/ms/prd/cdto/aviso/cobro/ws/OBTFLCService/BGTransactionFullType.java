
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
 * <p>Clase Java para BGTransaction-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="BGTransaction-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="TXNID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="USERREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EFFECTIVEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="CONTRACTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONTRACTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRACTSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EXPIRYDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="BACKEDBYLOAN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENTCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GUARANTEEBLOCKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REISSUE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REISSUEREASON" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="EVENTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Parties" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LANGCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTYCIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTYTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTADDLIN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISSBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ALTPARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "BGTransaction-Full-Type", propOrder = {
    "txnid",
    "userrefno",
    "issuedate",
    "effectivedate",
    "contractamt",
    "contractccy",
    "contractstatus",
    "tenor",
    "expirydate",
    "backedbyloan",
    "eventcode",
    "source",
    "guaranteeblocktype",
    "reissue",
    "reissuereason",
    "eventseqno",
    "contractrefno",
    "parties"
})
public class BGTransactionFullType {

    @XmlElement(name = "TXNID")
    protected String txnid;
    @XmlElement(name = "USERREFNO")
    protected String userrefno;
    @XmlElement(name = "ISSUEDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issuedate;
    @XmlElement(name = "EFFECTIVEDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effectivedate;
    @XmlElement(name = "CONTRACTAMT")
    protected BigDecimal contractamt;
    @XmlElement(name = "CONTRACTCCY")
    protected String contractccy;
    @XmlElement(name = "CONTRACTSTATUS")
    protected String contractstatus;
    @XmlElement(name = "TENOR")
    protected String tenor;
    @XmlElement(name = "EXPIRYDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expirydate;
    @XmlElement(name = "BACKEDBYLOAN")
    protected String backedbyloan;
    @XmlElement(name = "EVENTCODE")
    protected String eventcode;
    @XmlElement(name = "SOURCE")
    protected String source;
    @XmlElement(name = "GUARANTEEBLOCKTYPE")
    protected String guaranteeblocktype;
    @XmlElement(name = "REISSUE")
    protected String reissue;
    @XmlElement(name = "REISSUEREASON")
    protected String reissuereason;
    @XmlElement(name = "EVENTSEQNO")
    protected BigDecimal eventseqno;
    @XmlElement(name = "CONTRACTREFNO")
    protected String contractrefno;
    @XmlElement(name = "Parties")
    protected List<BGTransactionFullType.Parties> parties;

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
     * Obtiene el valor de la propiedad userrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUSERREFNO() {
        return userrefno;
    }

    /**
     * Define el valor de la propiedad userrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUSERREFNO(String value) {
        this.userrefno = value;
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
     * Obtiene el valor de la propiedad effectivedate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEFFECTIVEDATE() {
        return effectivedate;
    }

    /**
     * Define el valor de la propiedad effectivedate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEFFECTIVEDATE(XMLGregorianCalendar value) {
        this.effectivedate = value;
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
     * Obtiene el valor de la propiedad contractstatus.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTSTATUS() {
        return contractstatus;
    }

    /**
     * Define el valor de la propiedad contractstatus.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTSTATUS(String value) {
        this.contractstatus = value;
    }

    /**
     * Obtiene el valor de la propiedad tenor.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTENOR() {
        return tenor;
    }

    /**
     * Define el valor de la propiedad tenor.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTENOR(String value) {
        this.tenor = value;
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
     * Obtiene el valor de la propiedad backedbyloan.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBACKEDBYLOAN() {
        return backedbyloan;
    }

    /**
     * Define el valor de la propiedad backedbyloan.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBACKEDBYLOAN(String value) {
        this.backedbyloan = value;
    }

    /**
     * Obtiene el valor de la propiedad eventcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEVENTCODE() {
        return eventcode;
    }

    /**
     * Define el valor de la propiedad eventcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEVENTCODE(String value) {
        this.eventcode = value;
    }

    /**
     * Obtiene el valor de la propiedad source.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSOURCE() {
        return source;
    }

    /**
     * Define el valor de la propiedad source.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSOURCE(String value) {
        this.source = value;
    }

    /**
     * Obtiene el valor de la propiedad guaranteeblocktype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGUARANTEEBLOCKTYPE() {
        return guaranteeblocktype;
    }

    /**
     * Define el valor de la propiedad guaranteeblocktype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGUARANTEEBLOCKTYPE(String value) {
        this.guaranteeblocktype = value;
    }

    /**
     * Obtiene el valor de la propiedad reissue.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREISSUE() {
        return reissue;
    }

    /**
     * Define el valor de la propiedad reissue.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREISSUE(String value) {
        this.reissue = value;
    }

    /**
     * Obtiene el valor de la propiedad reissuereason.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREISSUEREASON() {
        return reissuereason;
    }

    /**
     * Define el valor de la propiedad reissuereason.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREISSUEREASON(String value) {
        this.reissuereason = value;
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
     * Gets the value of the parties property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the parties property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getParties().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BGTransactionFullType.Parties }
     * 
     * 
     * @return
     *     The value of the parties property.
     */
    public List<BGTransactionFullType.Parties> getParties() {
        if (parties == null) {
            parties = new ArrayList<>();
        }
        return this.parties;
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
     *         <element name="CONTRACTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LANGCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTYCIFID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTYTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTADDLIN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRYCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISSBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ALTPARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "contractrefno",
        "custrefdate",
        "langcd",
        "partycifid",
        "partytype",
        "custname",
        "custaddlin1",
        "custaddlin2",
        "countrycd",
        "custrefno",
        "issbank",
        "esn",
        "templateid",
        "altpartyid"
    })
    public static class Parties {

        @XmlElement(name = "CONTRACTREFNO")
        protected String contractrefno;
        @XmlElement(name = "CUSTREFDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar custrefdate;
        @XmlElement(name = "LANGCD")
        protected String langcd;
        @XmlElement(name = "PARTYCIFID")
        protected String partycifid;
        @XmlElement(name = "PARTYTYPE")
        protected String partytype;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "CUSTADDLIN1")
        protected String custaddlin1;
        @XmlElement(name = "CUSTADDLIN2")
        protected String custaddlin2;
        @XmlElement(name = "COUNTRYCD")
        protected String countrycd;
        @XmlElement(name = "CUSTREFNO")
        protected String custrefno;
        @XmlElement(name = "ISSBANK")
        protected String issbank;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "TEMPLATEID")
        protected String templateid;
        @XmlElement(name = "ALTPARTYID")
        protected String altpartyid;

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
         * Obtiene el valor de la propiedad custrefdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getCUSTREFDATE() {
            return custrefdate;
        }

        /**
         * Define el valor de la propiedad custrefdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setCUSTREFDATE(XMLGregorianCalendar value) {
            this.custrefdate = value;
        }

        /**
         * Obtiene el valor de la propiedad langcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLANGCD() {
            return langcd;
        }

        /**
         * Define el valor de la propiedad langcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLANGCD(String value) {
            this.langcd = value;
        }

        /**
         * Obtiene el valor de la propiedad partycifid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYCIFID() {
            return partycifid;
        }

        /**
         * Define el valor de la propiedad partycifid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYCIFID(String value) {
            this.partycifid = value;
        }

        /**
         * Obtiene el valor de la propiedad partytype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYTYPE() {
            return partytype;
        }

        /**
         * Define el valor de la propiedad partytype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYTYPE(String value) {
            this.partytype = value;
        }

        /**
         * Obtiene el valor de la propiedad custname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTNAME() {
            return custname;
        }

        /**
         * Define el valor de la propiedad custname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTNAME(String value) {
            this.custname = value;
        }

        /**
         * Obtiene el valor de la propiedad custaddlin1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTADDLIN1() {
            return custaddlin1;
        }

        /**
         * Define el valor de la propiedad custaddlin1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTADDLIN1(String value) {
            this.custaddlin1 = value;
        }

        /**
         * Obtiene el valor de la propiedad custaddlin2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTADDLIN2() {
            return custaddlin2;
        }

        /**
         * Define el valor de la propiedad custaddlin2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTADDLIN2(String value) {
            this.custaddlin2 = value;
        }

        /**
         * Obtiene el valor de la propiedad countrycd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRYCD() {
            return countrycd;
        }

        /**
         * Define el valor de la propiedad countrycd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRYCD(String value) {
            this.countrycd = value;
        }

        /**
         * Obtiene el valor de la propiedad custrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTREFNO() {
            return custrefno;
        }

        /**
         * Define el valor de la propiedad custrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTREFNO(String value) {
            this.custrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad issbank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISSBANK() {
            return issbank;
        }

        /**
         * Define el valor de la propiedad issbank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISSBANK(String value) {
            this.issbank = value;
        }

        /**
         * Obtiene el valor de la propiedad esn.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getESN() {
            return esn;
        }

        /**
         * Define el valor de la propiedad esn.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setESN(BigDecimal value) {
            this.esn = value;
        }

        /**
         * Obtiene el valor de la propiedad templateid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTEMPLATEID() {
            return templateid;
        }

        /**
         * Define el valor de la propiedad templateid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTEMPLATEID(String value) {
            this.templateid = value;
        }

        /**
         * Obtiene el valor de la propiedad altpartyid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALTPARTYID() {
            return altpartyid;
        }

        /**
         * Define el valor de la propiedad altpartyid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALTPARTYID(String value) {
            this.altpartyid = value;
        }

    }

}
