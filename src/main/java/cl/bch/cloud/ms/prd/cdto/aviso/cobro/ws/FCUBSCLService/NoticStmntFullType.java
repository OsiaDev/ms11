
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
 * <p>Clase Java para NoticStmnt-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="NoticStmnt-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRDDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Bill-Ntc" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COND_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NUM_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BILLING_NOTICE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Revision-Notc" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NUMDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Deliquency-Notc" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COND_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NUM_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ddnotc-Det" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NUM_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Stmtotrs-Det" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COND_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="FREQDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Prd-Notc" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="NOTICE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COND_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NUMDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOTICE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Condition" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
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
@XmlType(name = "NoticStmnt-Full-Type", propOrder = {
    "prdcd",
    "prddesc",
    "billNtc",
    "revisionNotc",
    "deliquencyNotc",
    "ddnotcDet",
    "stmtotrsDet",
    "prdNotc",
    "condition"
})
public class NoticStmntFullType {

    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "PRDDESC")
    protected String prddesc;
    @XmlElement(name = "Bill-Ntc")
    protected List<NoticStmntFullType.BillNtc> billNtc;
    @XmlElement(name = "Revision-Notc")
    protected List<NoticStmntFullType.RevisionNotc> revisionNotc;
    @XmlElement(name = "Deliquency-Notc")
    protected List<NoticStmntFullType.DeliquencyNotc> deliquencyNotc;
    @XmlElement(name = "Ddnotc-Det")
    protected List<NoticStmntFullType.DdnotcDet> ddnotcDet;
    @XmlElement(name = "Stmtotrs-Det")
    protected List<NoticStmntFullType.StmtotrsDet> stmtotrsDet;
    @XmlElement(name = "Prd-Notc")
    protected List<NoticStmntFullType.PrdNotc> prdNotc;
    @XmlElement(name = "Condition")
    protected NoticStmntFullType.Condition condition;

    /**
     * Obtiene el valor de la propiedad prdcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDCD() {
        return prdcd;
    }

    /**
     * Define el valor de la propiedad prdcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDCD(String value) {
        this.prdcd = value;
    }

    /**
     * Obtiene el valor de la propiedad prddesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRDDESC() {
        return prddesc;
    }

    /**
     * Define el valor de la propiedad prddesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRDDESC(String value) {
        this.prddesc = value;
    }

    /**
     * Gets the value of the billNtc property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the billNtc property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBillNtc().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link NoticStmntFullType.BillNtc }
     * 
     * 
     * @return
     *     The value of the billNtc property.
     */
    public List<NoticStmntFullType.BillNtc> getBillNtc() {
        if (billNtc == null) {
            billNtc = new ArrayList<>();
        }
        return this.billNtc;
    }

    /**
     * Gets the value of the revisionNotc property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the revisionNotc property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRevisionNotc().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link NoticStmntFullType.RevisionNotc }
     * 
     * 
     * @return
     *     The value of the revisionNotc property.
     */
    public List<NoticStmntFullType.RevisionNotc> getRevisionNotc() {
        if (revisionNotc == null) {
            revisionNotc = new ArrayList<>();
        }
        return this.revisionNotc;
    }

    /**
     * Gets the value of the deliquencyNotc property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the deliquencyNotc property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDeliquencyNotc().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link NoticStmntFullType.DeliquencyNotc }
     * 
     * 
     * @return
     *     The value of the deliquencyNotc property.
     */
    public List<NoticStmntFullType.DeliquencyNotc> getDeliquencyNotc() {
        if (deliquencyNotc == null) {
            deliquencyNotc = new ArrayList<>();
        }
        return this.deliquencyNotc;
    }

    /**
     * Gets the value of the ddnotcDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ddnotcDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDdnotcDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link NoticStmntFullType.DdnotcDet }
     * 
     * 
     * @return
     *     The value of the ddnotcDet property.
     */
    public List<NoticStmntFullType.DdnotcDet> getDdnotcDet() {
        if (ddnotcDet == null) {
            ddnotcDet = new ArrayList<>();
        }
        return this.ddnotcDet;
    }

    /**
     * Gets the value of the stmtotrsDet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the stmtotrsDet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getStmtotrsDet().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link NoticStmntFullType.StmtotrsDet }
     * 
     * 
     * @return
     *     The value of the stmtotrsDet property.
     */
    public List<NoticStmntFullType.StmtotrsDet> getStmtotrsDet() {
        if (stmtotrsDet == null) {
            stmtotrsDet = new ArrayList<>();
        }
        return this.stmtotrsDet;
    }

    /**
     * Gets the value of the prdNotc property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the prdNotc property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPrdNotc().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link NoticStmntFullType.PrdNotc }
     * 
     * 
     * @return
     *     The value of the prdNotc property.
     */
    public List<NoticStmntFullType.PrdNotc> getPrdNotc() {
        if (prdNotc == null) {
            prdNotc = new ArrayList<>();
        }
        return this.prdNotc;
    }

    /**
     * Obtiene el valor de la propiedad condition.
     * 
     * @return
     *     possible object is
     *     {@link NoticStmntFullType.Condition }
     *     
     */
    public NoticStmntFullType.Condition getCondition() {
        return condition;
    }

    /**
     * Define el valor de la propiedad condition.
     * 
     * @param value
     *     allowed object is
     *     {@link NoticStmntFullType.Condition }
     *     
     */
    public void setCondition(NoticStmntFullType.Condition value) {
        this.condition = value;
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
     *         <element name="COND_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NUM_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BILLING_NOTICE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "condno",
        "cond",
        "numdays",
        "frmt",
        "billingnoticebasis"
    })
    public static class BillNtc {

        @XmlElement(name = "COND_NO")
        protected BigDecimal condno;
        @XmlElement(name = "COND")
        protected String cond;
        @XmlElement(name = "NUM_DAYS")
        protected BigDecimal numdays;
        @XmlElement(name = "FRMT")
        protected String frmt;
        @XmlElement(name = "BILLING_NOTICE_BASIS")
        protected String billingnoticebasis;

        /**
         * Obtiene el valor de la propiedad condno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONDNO() {
            return condno;
        }

        /**
         * Define el valor de la propiedad condno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONDNO(BigDecimal value) {
            this.condno = value;
        }

        /**
         * Obtiene el valor de la propiedad cond.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOND() {
            return cond;
        }

        /**
         * Define el valor de la propiedad cond.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOND(String value) {
            this.cond = value;
        }

        /**
         * Obtiene el valor de la propiedad numdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNUMDAYS() {
            return numdays;
        }

        /**
         * Define el valor de la propiedad numdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNUMDAYS(BigDecimal value) {
            this.numdays = value;
        }

        /**
         * Obtiene el valor de la propiedad frmt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFRMT() {
            return frmt;
        }

        /**
         * Define el valor de la propiedad frmt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFRMT(String value) {
            this.frmt = value;
        }

        /**
         * Obtiene el valor de la propiedad billingnoticebasis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBILLINGNOTICEBASIS() {
            return billingnoticebasis;
        }

        /**
         * Define el valor de la propiedad billingnoticebasis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBILLINGNOTICEBASIS(String value) {
            this.billingnoticebasis = value;
        }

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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class Condition {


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
     *         <element name="CONDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NUM_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "condno",
        "cond",
        "numdays",
        "txncd",
        "frmt"
    })
    public static class DdnotcDet {

        @XmlElement(name = "CONDNO")
        protected BigDecimal condno;
        @XmlElement(name = "COND")
        protected String cond;
        @XmlElement(name = "NUM_DAYS")
        protected BigDecimal numdays;
        @XmlElement(name = "TXNCD")
        protected String txncd;
        @XmlElement(name = "FRMT")
        protected String frmt;

        /**
         * Obtiene el valor de la propiedad condno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONDNO() {
            return condno;
        }

        /**
         * Define el valor de la propiedad condno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONDNO(BigDecimal value) {
            this.condno = value;
        }

        /**
         * Obtiene el valor de la propiedad cond.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOND() {
            return cond;
        }

        /**
         * Define el valor de la propiedad cond.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOND(String value) {
            this.cond = value;
        }

        /**
         * Obtiene el valor de la propiedad numdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNUMDAYS() {
            return numdays;
        }

        /**
         * Define el valor de la propiedad numdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNUMDAYS(BigDecimal value) {
            this.numdays = value;
        }

        /**
         * Obtiene el valor de la propiedad txncd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNCD() {
            return txncd;
        }

        /**
         * Define el valor de la propiedad txncd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNCD(String value) {
            this.txncd = value;
        }

        /**
         * Obtiene el valor de la propiedad frmt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFRMT() {
            return frmt;
        }

        /**
         * Define el valor de la propiedad frmt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFRMT(String value) {
            this.frmt = value;
        }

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
     *         <element name="COND_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NUM_DAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "condno",
        "cond",
        "numdays",
        "frmt",
        "freq"
    })
    public static class DeliquencyNotc {

        @XmlElement(name = "COND_NO")
        protected BigDecimal condno;
        @XmlElement(name = "COND")
        protected String cond;
        @XmlElement(name = "NUM_DAYS")
        protected BigDecimal numdays;
        @XmlElement(name = "FRMT")
        protected String frmt;
        @XmlElement(name = "FREQ")
        protected BigDecimal freq;

        /**
         * Obtiene el valor de la propiedad condno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONDNO() {
            return condno;
        }

        /**
         * Define el valor de la propiedad condno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONDNO(BigDecimal value) {
            this.condno = value;
        }

        /**
         * Obtiene el valor de la propiedad cond.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOND() {
            return cond;
        }

        /**
         * Define el valor de la propiedad cond.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOND(String value) {
            this.cond = value;
        }

        /**
         * Obtiene el valor de la propiedad numdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNUMDAYS() {
            return numdays;
        }

        /**
         * Define el valor de la propiedad numdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNUMDAYS(BigDecimal value) {
            this.numdays = value;
        }

        /**
         * Obtiene el valor de la propiedad frmt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFRMT() {
            return frmt;
        }

        /**
         * Define el valor de la propiedad frmt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFRMT(String value) {
            this.frmt = value;
        }

        /**
         * Obtiene el valor de la propiedad freq.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFREQ() {
            return freq;
        }

        /**
         * Define el valor de la propiedad freq.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFREQ(BigDecimal value) {
            this.freq = value;
        }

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
     *         <element name="NOTICE_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COND_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TENOR" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NUMDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TXNCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOTICE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "noticeid",
        "condno",
        "cond",
        "frmt",
        "freq",
        "startdt",
        "tenor",
        "numdays",
        "txncd",
        "notice"
    })
    public static class PrdNotc {

        @XmlElement(name = "NOTICE_ID")
        protected String noticeid;
        @XmlElement(name = "COND_NO")
        protected BigDecimal condno;
        @XmlElement(name = "COND")
        protected String cond;
        @XmlElement(name = "FRMT")
        protected String frmt;
        @XmlElement(name = "FREQ")
        protected String freq;
        @XmlElement(name = "STARTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar startdt;
        @XmlElement(name = "TENOR")
        protected BigDecimal tenor;
        @XmlElement(name = "NUMDAYS")
        protected BigDecimal numdays;
        @XmlElement(name = "TXNCD")
        protected String txncd;
        @XmlElement(name = "NOTICE")
        protected String notice;

        /**
         * Obtiene el valor de la propiedad noticeid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNOTICEID() {
            return noticeid;
        }

        /**
         * Define el valor de la propiedad noticeid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNOTICEID(String value) {
            this.noticeid = value;
        }

        /**
         * Obtiene el valor de la propiedad condno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONDNO() {
            return condno;
        }

        /**
         * Define el valor de la propiedad condno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONDNO(BigDecimal value) {
            this.condno = value;
        }

        /**
         * Obtiene el valor de la propiedad cond.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOND() {
            return cond;
        }

        /**
         * Define el valor de la propiedad cond.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOND(String value) {
            this.cond = value;
        }

        /**
         * Obtiene el valor de la propiedad frmt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFRMT() {
            return frmt;
        }

        /**
         * Define el valor de la propiedad frmt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFRMT(String value) {
            this.frmt = value;
        }

        /**
         * Obtiene el valor de la propiedad freq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQ() {
            return freq;
        }

        /**
         * Define el valor de la propiedad freq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQ(String value) {
            this.freq = value;
        }

        /**
         * Obtiene el valor de la propiedad startdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSTARTDT() {
            return startdt;
        }

        /**
         * Define el valor de la propiedad startdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSTARTDT(XMLGregorianCalendar value) {
            this.startdt = value;
        }

        /**
         * Obtiene el valor de la propiedad tenor.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTENOR() {
            return tenor;
        }

        /**
         * Define el valor de la propiedad tenor.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTENOR(BigDecimal value) {
            this.tenor = value;
        }

        /**
         * Obtiene el valor de la propiedad numdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNUMDAYS() {
            return numdays;
        }

        /**
         * Define el valor de la propiedad numdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNUMDAYS(BigDecimal value) {
            this.numdays = value;
        }

        /**
         * Obtiene el valor de la propiedad txncd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTXNCD() {
            return txncd;
        }

        /**
         * Define el valor de la propiedad txncd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTXNCD(String value) {
            this.txncd = value;
        }

        /**
         * Obtiene el valor de la propiedad notice.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNOTICE() {
            return notice;
        }

        /**
         * Define el valor de la propiedad notice.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNOTICE(String value) {
            this.notice = value;
        }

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
     *         <element name="CONDNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NUMDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "condno",
        "cond",
        "numdays",
        "frmt"
    })
    public static class RevisionNotc {

        @XmlElement(name = "CONDNO")
        protected BigDecimal condno;
        @XmlElement(name = "COND")
        protected String cond;
        @XmlElement(name = "NUMDAYS")
        protected BigDecimal numdays;
        @XmlElement(name = "FRMT")
        protected String frmt;

        /**
         * Obtiene el valor de la propiedad condno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONDNO() {
            return condno;
        }

        /**
         * Define el valor de la propiedad condno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONDNO(BigDecimal value) {
            this.condno = value;
        }

        /**
         * Obtiene el valor de la propiedad cond.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOND() {
            return cond;
        }

        /**
         * Define el valor de la propiedad cond.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOND(String value) {
            this.cond = value;
        }

        /**
         * Obtiene el valor de la propiedad numdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNUMDAYS() {
            return numdays;
        }

        /**
         * Define el valor de la propiedad numdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNUMDAYS(BigDecimal value) {
            this.numdays = value;
        }

        /**
         * Obtiene el valor de la propiedad frmt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFRMT() {
            return frmt;
        }

        /**
         * Define el valor de la propiedad frmt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFRMT(String value) {
            this.frmt = value;
        }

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
     *         <element name="COND_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STARTDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="FREQDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FRMT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "condno",
        "cond",
        "freq",
        "startdt",
        "freqdays",
        "frmt",
        "msgtype"
    })
    public static class StmtotrsDet {

        @XmlElement(name = "COND_NO")
        protected BigDecimal condno;
        @XmlElement(name = "COND")
        protected String cond;
        @XmlElement(name = "FREQ")
        protected String freq;
        @XmlElement(name = "STARTDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar startdt;
        @XmlElement(name = "FREQDAYS")
        protected BigDecimal freqdays;
        @XmlElement(name = "FRMT")
        protected String frmt;
        @XmlElement(name = "MSG_TYPE")
        protected String msgtype;

        /**
         * Obtiene el valor de la propiedad condno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCONDNO() {
            return condno;
        }

        /**
         * Define el valor de la propiedad condno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCONDNO(BigDecimal value) {
            this.condno = value;
        }

        /**
         * Obtiene el valor de la propiedad cond.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOND() {
            return cond;
        }

        /**
         * Define el valor de la propiedad cond.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOND(String value) {
            this.cond = value;
        }

        /**
         * Obtiene el valor de la propiedad freq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFREQ() {
            return freq;
        }

        /**
         * Define el valor de la propiedad freq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFREQ(String value) {
            this.freq = value;
        }

        /**
         * Obtiene el valor de la propiedad startdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getSTARTDT() {
            return startdt;
        }

        /**
         * Define el valor de la propiedad startdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setSTARTDT(XMLGregorianCalendar value) {
            this.startdt = value;
        }

        /**
         * Obtiene el valor de la propiedad freqdays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFREQDAYS() {
            return freqdays;
        }

        /**
         * Define el valor de la propiedad freqdays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFREQDAYS(BigDecimal value) {
            this.freqdays = value;
        }

        /**
         * Obtiene el valor de la propiedad frmt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFRMT() {
            return frmt;
        }

        /**
         * Define el valor de la propiedad frmt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFRMT(String value) {
            this.frmt = value;
        }

        /**
         * Obtiene el valor de la propiedad msgtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSGTYPE() {
            return msgtype;
        }

        /**
         * Define el valor de la propiedad msgtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSGTYPE(String value) {
            this.msgtype = value;
        }

    }

}
