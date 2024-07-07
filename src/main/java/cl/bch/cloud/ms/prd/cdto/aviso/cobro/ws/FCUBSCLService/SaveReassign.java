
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
 * <p>Clase Java para SaveReassign complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="SaveReassign">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="SCODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="OTHAPPLCNT" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="LINKAGES" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="LIQUIDATIONORDER" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="RATE_CHG_ACTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LC_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PURCHASE_ORD_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SaveReassign", propOrder = {
    "scode",
    "xref",
    "accno",
    "brn",
    "custid",
    "othapplcnt",
    "linkages",
    "liquidationorder",
    "ratechgaction",
    "lcrefno",
    "purchaseordrefno"
})
public class SaveReassign {

    @XmlElement(name = "SCODE", required = true)
    protected String scode;
    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "ACCNO", required = true)
    protected String accno;
    @XmlElement(name = "BRN", required = true)
    protected String brn;
    @XmlElement(name = "CUSTID", required = true)
    protected String custid;
    @XmlElement(name = "OTHAPPLCNT")
    protected SaveReassign.OTHAPPLCNT othapplcnt;
    @XmlElement(name = "LINKAGES")
    protected SaveReassign.LINKAGES linkages;
    @XmlElement(name = "LIQUIDATIONORDER")
    protected List<SaveReassign.LIQUIDATIONORDER> liquidationorder;
    @XmlElement(name = "RATE_CHG_ACTION")
    protected String ratechgaction;
    @XmlElement(name = "LC_REF_NO")
    protected String lcrefno;
    @XmlElement(name = "PURCHASE_ORD_REF_NO")
    protected String purchaseordrefno;

    /**
     * Obtiene el valor de la propiedad scode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCODE() {
        return scode;
    }

    /**
     * Define el valor de la propiedad scode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCODE(String value) {
        this.scode = value;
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
     * Obtiene el valor de la propiedad othapplcnt.
     * 
     * @return
     *     possible object is
     *     {@link SaveReassign.OTHAPPLCNT }
     *     
     */
    public SaveReassign.OTHAPPLCNT getOTHAPPLCNT() {
        return othapplcnt;
    }

    /**
     * Define el valor de la propiedad othapplcnt.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveReassign.OTHAPPLCNT }
     *     
     */
    public void setOTHAPPLCNT(SaveReassign.OTHAPPLCNT value) {
        this.othapplcnt = value;
    }

    /**
     * Obtiene el valor de la propiedad linkages.
     * 
     * @return
     *     possible object is
     *     {@link SaveReassign.LINKAGES }
     *     
     */
    public SaveReassign.LINKAGES getLINKAGES() {
        return linkages;
    }

    /**
     * Define el valor de la propiedad linkages.
     * 
     * @param value
     *     allowed object is
     *     {@link SaveReassign.LINKAGES }
     *     
     */
    public void setLINKAGES(SaveReassign.LINKAGES value) {
        this.linkages = value;
    }

    /**
     * Gets the value of the liquidationorder property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the liquidationorder property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLIQUIDATIONORDER().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SaveReassign.LIQUIDATIONORDER }
     * 
     * 
     * @return
     *     The value of the liquidationorder property.
     */
    public List<SaveReassign.LIQUIDATIONORDER> getLIQUIDATIONORDER() {
        if (liquidationorder == null) {
            liquidationorder = new ArrayList<>();
        }
        return this.liquidationorder;
    }

    /**
     * Obtiene el valor de la propiedad ratechgaction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRATECHGACTION() {
        return ratechgaction;
    }

    /**
     * Define el valor de la propiedad ratechgaction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRATECHGACTION(String value) {
        this.ratechgaction = value;
    }

    /**
     * Obtiene el valor de la propiedad lcrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLCREFNO() {
        return lcrefno;
    }

    /**
     * Define el valor de la propiedad lcrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLCREFNO(String value) {
        this.lcrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad purchaseordrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPURCHASEORDREFNO() {
        return purchaseordrefno;
    }

    /**
     * Define el valor de la propiedad purchaseordrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPURCHASEORDREFNO(String value) {
        this.purchaseordrefno = value;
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
     *         <element name="LINKTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SECPORTION" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "linktype",
        "linkrefno",
        "linkamt",
        "custid",
        "secportion"
    })
    public static class LINKAGES {

        @XmlElement(name = "LINKTYPE")
        protected String linktype;
        @XmlElement(name = "LINKREFNO")
        protected String linkrefno;
        @XmlElement(name = "LINKAMT")
        protected BigDecimal linkamt;
        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "SECPORTION")
        protected BigDecimal secportion;

        /**
         * Obtiene el valor de la propiedad linktype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKTYPE() {
            return linktype;
        }

        /**
         * Define el valor de la propiedad linktype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKTYPE(String value) {
            this.linktype = value;
        }

        /**
         * Obtiene el valor de la propiedad linkrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKREFNO() {
            return linkrefno;
        }

        /**
         * Define el valor de la propiedad linkrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKREFNO(String value) {
            this.linkrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad linkamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKAMT() {
            return linkamt;
        }

        /**
         * Define el valor de la propiedad linkamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKAMT(BigDecimal value) {
            this.linkamt = value;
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
         * Obtiene el valor de la propiedad secportion.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSECPORTION() {
            return secportion;
        }

        /**
         * Define el valor de la propiedad secportion.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSECPORTION(BigDecimal value) {
            this.secportion = value;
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
     *         <element name="STAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQORDER" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "stat",
        "comp",
        "liqorder"
    })
    public static class LIQUIDATIONORDER {

        @XmlElement(name = "STAT")
        protected String stat;
        @XmlElement(name = "COMP")
        protected String comp;
        @XmlElement(name = "LIQORDER")
        protected BigDecimal liqorder;

        /**
         * Obtiene el valor de la propiedad stat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTAT() {
            return stat;
        }

        /**
         * Define el valor de la propiedad stat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTAT(String value) {
            this.stat = value;
        }

        /**
         * Obtiene el valor de la propiedad comp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMP() {
            return comp;
        }

        /**
         * Define el valor de la propiedad comp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMP(String value) {
            this.comp = value;
        }

        /**
         * Obtiene el valor de la propiedad liqorder.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIQORDER() {
            return liqorder;
        }

        /**
         * Define el valor de la propiedad liqorder.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIQORDER(BigDecimal value) {
            this.liqorder = value;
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
     *         <element name="CUSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RESP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIABPERCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LIABAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "custid",
        "custname",
        "resp",
        "liabpercnt",
        "liabamt",
        "effdt"
    })
    public static class OTHAPPLCNT {

        @XmlElement(name = "CUSTID")
        protected String custid;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "RESP")
        protected String resp;
        @XmlElement(name = "LIABPERCNT")
        protected BigDecimal liabpercnt;
        @XmlElement(name = "LIABAMT")
        protected BigDecimal liabamt;
        @XmlElement(name = "EFFDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;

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
         * Obtiene el valor de la propiedad resp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRESP() {
            return resp;
        }

        /**
         * Define el valor de la propiedad resp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRESP(String value) {
            this.resp = value;
        }

        /**
         * Obtiene el valor de la propiedad liabpercnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIABPERCNT() {
            return liabpercnt;
        }

        /**
         * Define el valor de la propiedad liabpercnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIABPERCNT(BigDecimal value) {
            this.liabpercnt = value;
        }

        /**
         * Obtiene el valor de la propiedad liabamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIABAMT() {
            return liabamt;
        }

        /**
         * Define el valor de la propiedad liabamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIABAMT(BigDecimal value) {
            this.liabamt = value;
        }

        /**
         * Obtiene el valor de la propiedad effdt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getEFFDT() {
            return effdt;
        }

        /**
         * Define el valor de la propiedad effdt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setEFFDT(XMLGregorianCalendar value) {
            this.effdt = value;
        }

    }

}
