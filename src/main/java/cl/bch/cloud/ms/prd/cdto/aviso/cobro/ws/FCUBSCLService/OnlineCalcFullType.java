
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
 * <p>Clase Java para OnlineCalc-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="OnlineCalc-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="LIMITDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="PREPMNTFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ONLINECALCDET" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LIMITDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TXNFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CLCOMP_ONLINE_CALC" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTOVDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTNOTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTOVDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ADJDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTNOTDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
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
@XmlType(name = "OnlineCalc-Full-Type", propOrder = {
    "altaccno",
    "valdt",
    "limitdt",
    "prepmntflg",
    "xref",
    "accno",
    "brn",
    "onlinecalcdet"
})
public class OnlineCalcFullType {

    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "VALDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar valdt;
    @XmlElement(name = "LIMITDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar limitdt;
    @XmlElement(name = "PREPMNTFLG")
    protected String prepmntflg;
    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "ACCNO")
    protected String accno;
    @XmlElement(name = "BRN")
    protected String brn;
    @XmlElement(name = "ONLINECALCDET")
    protected OnlineCalcFullType.ONLINECALCDET onlinecalcdet;

    /**
     * Obtiene el valor de la propiedad altaccno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTACCNO() {
        return altaccno;
    }

    /**
     * Define el valor de la propiedad altaccno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTACCNO(String value) {
        this.altaccno = value;
    }

    /**
     * Obtiene el valor de la propiedad valdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getVALDT() {
        return valdt;
    }

    /**
     * Define el valor de la propiedad valdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setVALDT(XMLGregorianCalendar value) {
        this.valdt = value;
    }

    /**
     * Obtiene el valor de la propiedad limitdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getLIMITDT() {
        return limitdt;
    }

    /**
     * Define el valor de la propiedad limitdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setLIMITDT(XMLGregorianCalendar value) {
        this.limitdt = value;
    }

    /**
     * Obtiene el valor de la propiedad prepmntflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPREPMNTFLG() {
        return prepmntflg;
    }

    /**
     * Define el valor de la propiedad prepmntflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPREPMNTFLG(String value) {
        this.prepmntflg = value;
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
     * Obtiene el valor de la propiedad accno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCNO() {
        return accno;
    }

    /**
     * Define el valor de la propiedad accno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCNO(String value) {
        this.accno = value;
    }

    /**
     * Obtiene el valor de la propiedad brn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRN() {
        return brn;
    }

    /**
     * Define el valor de la propiedad brn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRN(String value) {
        this.brn = value;
    }

    /**
     * Obtiene el valor de la propiedad onlinecalcdet.
     * 
     * @return
     *     possible object is
     *     {@link OnlineCalcFullType.ONLINECALCDET }
     *     
     */
    public OnlineCalcFullType.ONLINECALCDET getONLINECALCDET() {
        return onlinecalcdet;
    }

    /**
     * Define el valor de la propiedad onlinecalcdet.
     * 
     * @param value
     *     allowed object is
     *     {@link OnlineCalcFullType.ONLINECALCDET }
     *     
     */
    public void setONLINECALCDET(OnlineCalcFullType.ONLINECALCDET value) {
        this.onlinecalcdet = value;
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
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LIMITDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TXNFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CLCOMP_ONLINE_CALC" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTOVDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTNOTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTOVDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ADJDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTNOTDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
    @XmlType(name = "", propOrder = {
        "accno",
        "brn",
        "altaccno",
        "custid",
        "custname",
        "prd",
        "ccy",
        "valdt",
        "limitdt",
        "txnflg",
        "xref",
        "clcomponlinecalc"
    })
    public static class ONLINECALCDET {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "ALTACCNO")
        protected String altaccno;
        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "PRD")
        protected String prd;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "VALDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "LIMITDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar limitdt;
        @XmlElement(name = "TXNFLG")
        protected String txnflg;
        @XmlElement(name = "XREF")
        protected String xref;
        @XmlElement(name = "CLCOMP_ONLINE_CALC")
        protected List<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> clcomponlinecalc;

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad altaccno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALTACCNO() {
            return altaccno;
        }

        /**
         * Define el valor de la propiedad altaccno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALTACCNO(String value) {
            this.altaccno = value;
        }

        /**
         * Obtiene el valor de la propiedad custid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTID() {
            return custid;
        }

        /**
         * Define el valor de la propiedad custid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTID(String value) {
            this.custid = value;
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
         * Obtiene el valor de la propiedad prd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRD() {
            return prd;
        }

        /**
         * Define el valor de la propiedad prd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRD(String value) {
            this.prd = value;
        }

        /**
         * Obtiene el valor de la propiedad ccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCY() {
            return ccy;
        }

        /**
         * Define el valor de la propiedad ccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCY(String value) {
            this.ccy = value;
        }

        /**
         * Obtiene el valor de la propiedad valdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getVALDT() {
            return valdt;
        }

        /**
         * Define el valor de la propiedad valdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setVALDT(XMLGregorianCalendar value) {
            this.valdt = value;
        }

        /**
         * Obtiene el valor de la propiedad limitdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getLIMITDT() {
            return limitdt;
        }

        /**
         * Define el valor de la propiedad limitdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setLIMITDT(XMLGregorianCalendar value) {
            this.limitdt = value;
        }

        /**
         * Obtiene el valor de la propiedad txnflg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNFLG() {
            return txnflg;
        }

        /**
         * Define el valor de la propiedad txnflg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNFLG(String value) {
            this.txnflg = value;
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
         * Gets the value of the clcomponlinecalc property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clcomponlinecalc property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLCOMPONLINECALC().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC }
         * 
         * 
         * @return
         *     The value of the clcomponlinecalc property.
         */
        public List<OnlineCalcFullType.ONLINECALCDET.CLCOMPONLINECALC> getCLCOMPONLINECALC() {
            if (clcomponlinecalc == null) {
                clcomponlinecalc = new ArrayList<>();
            }
            return this.clcomponlinecalc;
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
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTOVDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTNOTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTOVDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ADJDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTNOTDUELCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "compname",
            "comptype",
            "ccy",
            "amtdue",
            "amtlcy",
            "amtovdue",
            "adjdue",
            "amtnotdue",
            "amtreadjusted",
            "amtovduelcy",
            "adjduelcy",
            "amtnotduelcy"
        })
        public static class CLCOMPONLINECALC {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "COMPTYPE")
            protected String comptype;
            @XmlElement(name = "CCY")
            protected String ccy;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTLCY")
            protected BigDecimal amtlcy;
            @XmlElement(name = "AMTOVDUE")
            protected BigDecimal amtovdue;
            @XmlElement(name = "ADJDUE")
            protected BigDecimal adjdue;
            @XmlElement(name = "AMTNOTDUE")
            protected BigDecimal amtnotdue;
            @XmlElement(name = "AMTREADJUSTED")
            protected BigDecimal amtreadjusted;
            @XmlElement(name = "AMTOVDUELCY")
            protected BigDecimal amtovduelcy;
            @XmlElement(name = "ADJDUELCY")
            protected BigDecimal adjduelcy;
            @XmlElement(name = "AMTNOTDUELCY")
            protected BigDecimal amtnotduelcy;

            /**
             * Obtiene el valor de la propiedad compname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPNAME() {
                return compname;
            }

            /**
             * Define el valor de la propiedad compname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPNAME(String value) {
                this.compname = value;
            }

            /**
             * Obtiene el valor de la propiedad comptype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPTYPE() {
                return comptype;
            }

            /**
             * Define el valor de la propiedad comptype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPTYPE(String value) {
                this.comptype = value;
            }

            /**
             * Obtiene el valor de la propiedad ccy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCCY() {
                return ccy;
            }

            /**
             * Define el valor de la propiedad ccy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCCY(String value) {
                this.ccy = value;
            }

            /**
             * Obtiene el valor de la propiedad amtdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTDUE() {
                return amtdue;
            }

            /**
             * Define el valor de la propiedad amtdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTDUE(BigDecimal value) {
                this.amtdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtlcy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTLCY() {
                return amtlcy;
            }

            /**
             * Define el valor de la propiedad amtlcy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTLCY(BigDecimal value) {
                this.amtlcy = value;
            }

            /**
             * Obtiene el valor de la propiedad amtovdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTOVDUE() {
                return amtovdue;
            }

            /**
             * Define el valor de la propiedad amtovdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTOVDUE(BigDecimal value) {
                this.amtovdue = value;
            }

            /**
             * Obtiene el valor de la propiedad adjdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJDUE() {
                return adjdue;
            }

            /**
             * Define el valor de la propiedad adjdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJDUE(BigDecimal value) {
                this.adjdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtnotdue.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTNOTDUE() {
                return amtnotdue;
            }

            /**
             * Define el valor de la propiedad amtnotdue.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTNOTDUE(BigDecimal value) {
                this.amtnotdue = value;
            }

            /**
             * Obtiene el valor de la propiedad amtreadjusted.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTREADJUSTED() {
                return amtreadjusted;
            }

            /**
             * Define el valor de la propiedad amtreadjusted.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTREADJUSTED(BigDecimal value) {
                this.amtreadjusted = value;
            }

            /**
             * Obtiene el valor de la propiedad amtovduelcy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTOVDUELCY() {
                return amtovduelcy;
            }

            /**
             * Define el valor de la propiedad amtovduelcy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTOVDUELCY(BigDecimal value) {
                this.amtovduelcy = value;
            }

            /**
             * Obtiene el valor de la propiedad adjduelcy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getADJDUELCY() {
                return adjduelcy;
            }

            /**
             * Define el valor de la propiedad adjduelcy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setADJDUELCY(BigDecimal value) {
                this.adjduelcy = value;
            }

            /**
             * Obtiene el valor de la propiedad amtnotduelcy.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTNOTDUELCY() {
                return amtnotduelcy;
            }

            /**
             * Define el valor de la propiedad amtnotduelcy.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTNOTDUELCY(BigDecimal value) {
                this.amtnotduelcy = value;
            }

        }

    }

}
