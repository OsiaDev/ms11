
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
 * <p>Clase Java para QueryPMNTSchFullResponse complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="QueryPMNTSchFullResponse">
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
 *         <element name="AMTFIN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ACCSTA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="COMPDET" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FORMULATYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPSCH" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                             <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                             <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="SCHEDULE" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="COMPDETBYDUEDT" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="INSTLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="INSTLSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAIDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TOTAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTAMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="OVERDUEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCHEDBYDUEDT" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="EMIAMTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="EXPECTEDBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="UDEDET" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                   <element name="UDEVALS" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
 *         <element name="COMPBAL" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *                   <element name="LCY_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="UDFDETAILS" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLDNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "QueryPMNTSchFullResponse", propOrder = {
    "accno",
    "brn",
    "altaccno",
    "custid",
    "custname",
    "prd",
    "ccy",
    "amtfin",
    "accsta",
    "compdet",
    "compdetbyduedt",
    "udedet",
    "compbal",
    "udfdetails"
})
public class QueryPMNTSchFullResponse {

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
    @XmlElement(name = "AMTFIN")
    protected BigDecimal amtfin;
    @XmlElement(name = "ACCSTA")
    protected String accsta;
    @XmlElement(name = "COMPDET")
    protected List<QueryPMNTSchFullResponse.COMPDET> compdet;
    @XmlElement(name = "COMPDETBYDUEDT")
    protected List<QueryPMNTSchFullResponse.COMPDETBYDUEDT> compdetbyduedt;
    @XmlElement(name = "UDEDET")
    protected List<QueryPMNTSchFullResponse.UDEDET> udedet;
    @XmlElement(name = "COMPBAL")
    protected List<QueryPMNTSchFullResponse.COMPBAL> compbal;
    @XmlElement(name = "UDFDETAILS")
    protected QueryPMNTSchFullResponse.UDFDETAILS udfdetails;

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
     * Obtiene el valor de la propiedad amtfin.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAMTFIN() {
        return amtfin;
    }

    /**
     * Define el valor de la propiedad amtfin.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAMTFIN(BigDecimal value) {
        this.amtfin = value;
    }

    /**
     * Obtiene el valor de la propiedad accsta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCSTA() {
        return accsta;
    }

    /**
     * Define el valor de la propiedad accsta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCSTA(String value) {
        this.accsta = value;
    }

    /**
     * Gets the value of the compdet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the compdet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCOMPDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryPMNTSchFullResponse.COMPDET }
     * 
     * 
     * @return
     *     The value of the compdet property.
     */
    public List<QueryPMNTSchFullResponse.COMPDET> getCOMPDET() {
        if (compdet == null) {
            compdet = new ArrayList<>();
        }
        return this.compdet;
    }

    /**
     * Gets the value of the compdetbyduedt property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the compdetbyduedt property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCOMPDETBYDUEDT().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryPMNTSchFullResponse.COMPDETBYDUEDT }
     * 
     * 
     * @return
     *     The value of the compdetbyduedt property.
     */
    public List<QueryPMNTSchFullResponse.COMPDETBYDUEDT> getCOMPDETBYDUEDT() {
        if (compdetbyduedt == null) {
            compdetbyduedt = new ArrayList<>();
        }
        return this.compdetbyduedt;
    }

    /**
     * Gets the value of the udedet property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udedet property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDEDET().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryPMNTSchFullResponse.UDEDET }
     * 
     * 
     * @return
     *     The value of the udedet property.
     */
    public List<QueryPMNTSchFullResponse.UDEDET> getUDEDET() {
        if (udedet == null) {
            udedet = new ArrayList<>();
        }
        return this.udedet;
    }

    /**
     * Gets the value of the compbal property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the compbal property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCOMPBAL().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryPMNTSchFullResponse.COMPBAL }
     * 
     * 
     * @return
     *     The value of the compbal property.
     */
    public List<QueryPMNTSchFullResponse.COMPBAL> getCOMPBAL() {
        if (compbal == null) {
            compbal = new ArrayList<>();
        }
        return this.compbal;
    }

    /**
     * Obtiene el valor de la propiedad udfdetails.
     * 
     * @return
     *     possible object is
     *     {@link QueryPMNTSchFullResponse.UDFDETAILS }
     *     
     */
    public QueryPMNTSchFullResponse.UDFDETAILS getUDFDETAILS() {
        return udfdetails;
    }

    /**
     * Define el valor de la propiedad udfdetails.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryPMNTSchFullResponse.UDFDETAILS }
     *     
     */
    public void setUDFDETAILS(QueryPMNTSchFullResponse.UDFDETAILS value) {
        this.udfdetails = value;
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
     *         <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *         <element name="LCY_BAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "balance",
        "valdt",
        "lcybal"
    })
    public static class COMPBAL {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "BALANCE")
        protected BigDecimal balance;
        @XmlElement(name = "VALDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar valdt;
        @XmlElement(name = "LCY_BAL")
        protected BigDecimal lcybal;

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
         * Obtiene el valor de la propiedad balance.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBALANCE() {
            return balance;
        }

        /**
         * Define el valor de la propiedad balance.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBALANCE(BigDecimal value) {
            this.balance = value;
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
         * Obtiene el valor de la propiedad lcybal.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLCYBAL() {
            return lcybal;
        }

        /**
         * Define el valor de la propiedad lcybal.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLCYBAL(BigDecimal value) {
            this.lcybal = value;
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
     *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FORMULATYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DAYSMTH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DAYSYEAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAINCOMPFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PENALBASISCOMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINTFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLINTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="STTLMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPSCH" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *                   <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="SCHEDULE" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "compname",
        "compdesc",
        "comptype",
        "formulatyp",
        "daysmth",
        "daysyear",
        "maincompflag",
        "capitalized",
        "penalbasiscomp",
        "splintflag",
        "splintamt",
        "waiverflag",
        "sttlmtccy",
        "drpaymtmode",
        "crpaymtmode",
        "draccbrn",
        "craccbrn",
        "drprdacc",
        "compsch",
        "schedule"
    })
    public static class COMPDET {

        @XmlElement(name = "COMPNAME")
        protected String compname;
        @XmlElement(name = "COMPDESC")
        protected String compdesc;
        @XmlElement(name = "COMPTYPE")
        protected String comptype;
        @XmlElement(name = "FORMULATYP")
        protected String formulatyp;
        @XmlElement(name = "DAYSMTH")
        protected String daysmth;
        @XmlElement(name = "DAYSYEAR")
        protected String daysyear;
        @XmlElement(name = "MAINCOMPFLAG")
        protected String maincompflag;
        @XmlElement(name = "CAPITALIZED")
        protected String capitalized;
        @XmlElement(name = "PENALBASISCOMP")
        protected String penalbasiscomp;
        @XmlElement(name = "SPLINTFLAG")
        protected String splintflag;
        @XmlElement(name = "SPLINTAMT")
        protected BigDecimal splintamt;
        @XmlElement(name = "WAIVERFLAG")
        protected String waiverflag;
        @XmlElement(name = "STTLMTCCY")
        protected String sttlmtccy;
        @XmlElement(name = "DRPAYMTMODE")
        protected String drpaymtmode;
        @XmlElement(name = "CRPAYMTMODE")
        protected String crpaymtmode;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "DRPRDACC")
        protected String drprdacc;
        @XmlElement(name = "COMPSCH")
        protected List<QueryPMNTSchFullResponse.COMPDET.COMPSCH> compsch;
        @XmlElement(name = "SCHEDULE")
        protected List<QueryPMNTSchFullResponse.COMPDET.SCHEDULE> schedule;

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
         * Obtiene el valor de la propiedad compdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPDESC() {
            return compdesc;
        }

        /**
         * Define el valor de la propiedad compdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPDESC(String value) {
            this.compdesc = value;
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
         * Obtiene el valor de la propiedad formulatyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFORMULATYP() {
            return formulatyp;
        }

        /**
         * Define el valor de la propiedad formulatyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFORMULATYP(String value) {
            this.formulatyp = value;
        }

        /**
         * Obtiene el valor de la propiedad daysmth.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDAYSMTH() {
            return daysmth;
        }

        /**
         * Define el valor de la propiedad daysmth.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDAYSMTH(String value) {
            this.daysmth = value;
        }

        /**
         * Obtiene el valor de la propiedad daysyear.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDAYSYEAR() {
            return daysyear;
        }

        /**
         * Define el valor de la propiedad daysyear.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDAYSYEAR(String value) {
            this.daysyear = value;
        }

        /**
         * Obtiene el valor de la propiedad maincompflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMPFLAG() {
            return maincompflag;
        }

        /**
         * Define el valor de la propiedad maincompflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMPFLAG(String value) {
            this.maincompflag = value;
        }

        /**
         * Obtiene el valor de la propiedad capitalized.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCAPITALIZED() {
            return capitalized;
        }

        /**
         * Define el valor de la propiedad capitalized.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCAPITALIZED(String value) {
            this.capitalized = value;
        }

        /**
         * Obtiene el valor de la propiedad penalbasiscomp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPENALBASISCOMP() {
            return penalbasiscomp;
        }

        /**
         * Define el valor de la propiedad penalbasiscomp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPENALBASISCOMP(String value) {
            this.penalbasiscomp = value;
        }

        /**
         * Obtiene el valor de la propiedad splintflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPLINTFLAG() {
            return splintflag;
        }

        /**
         * Define el valor de la propiedad splintflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPLINTFLAG(String value) {
            this.splintflag = value;
        }

        /**
         * Obtiene el valor de la propiedad splintamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSPLINTAMT() {
            return splintamt;
        }

        /**
         * Define el valor de la propiedad splintamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSPLINTAMT(BigDecimal value) {
            this.splintamt = value;
        }

        /**
         * Obtiene el valor de la propiedad waiverflag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVERFLAG() {
            return waiverflag;
        }

        /**
         * Define el valor de la propiedad waiverflag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVERFLAG(String value) {
            this.waiverflag = value;
        }

        /**
         * Obtiene el valor de la propiedad sttlmtccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTTLMTCCY() {
            return sttlmtccy;
        }

        /**
         * Define el valor de la propiedad sttlmtccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTTLMTCCY(String value) {
            this.sttlmtccy = value;
        }

        /**
         * Obtiene el valor de la propiedad drpaymtmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMTMODE() {
            return drpaymtmode;
        }

        /**
         * Define el valor de la propiedad drpaymtmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMTMODE(String value) {
            this.drpaymtmode = value;
        }

        /**
         * Obtiene el valor de la propiedad crpaymtmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMTMODE() {
            return crpaymtmode;
        }

        /**
         * Define el valor de la propiedad crpaymtmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMTMODE(String value) {
            this.crpaymtmode = value;
        }

        /**
         * Obtiene el valor de la propiedad draccbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRACCBRN() {
            return draccbrn;
        }

        /**
         * Define el valor de la propiedad draccbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRACCBRN(String value) {
            this.draccbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad craccbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRACCBRN() {
            return craccbrn;
        }

        /**
         * Define el valor de la propiedad craccbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRACCBRN(String value) {
            this.craccbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad drprdacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPRDACC() {
            return drprdacc;
        }

        /**
         * Define el valor de la propiedad drprdacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPRDACC(String value) {
            this.drprdacc = value;
        }

        /**
         * Gets the value of the compsch property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compsch property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPSCH().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryPMNTSchFullResponse.COMPDET.COMPSCH }
         * 
         * 
         * @return
         *     The value of the compsch property.
         */
        public List<QueryPMNTSchFullResponse.COMPDET.COMPSCH> getCOMPSCH() {
            if (compsch == null) {
                compsch = new ArrayList<>();
            }
            return this.compsch;
        }

        /**
         * Gets the value of the schedule property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the schedule property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getSCHEDULE().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryPMNTSchFullResponse.COMPDET.SCHEDULE }
         * 
         * 
         * @return
         *     The value of the schedule property.
         */
        public List<QueryPMNTSchFullResponse.COMPDET.SCHEDULE> getSCHEDULE() {
            if (schedule == null) {
                schedule = new ArrayList<>();
            }
            return this.schedule;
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
         *         <element name="SCHTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FORMULA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FIRSTDUEDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
         *         <element name="NOOFSCH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="FREQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENDDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
         *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="WAIVERFLAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "schtype",
            "schflag",
            "formula",
            "firstduedt",
            "noofsch",
            "freq",
            "unit",
            "enddt",
            "amount",
            "capitalized",
            "waiverflag"
        })
        public static class COMPSCH {

            @XmlElement(name = "SCHTYPE")
            protected String schtype;
            @XmlElement(name = "SCHFLAG")
            protected String schflag;
            @XmlElement(name = "FORMULA")
            protected String formula;
            @XmlElement(name = "FIRSTDUEDT", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar firstduedt;
            @XmlElement(name = "NOOFSCH")
            protected BigDecimal noofsch;
            @XmlElement(name = "FREQ")
            protected String freq;
            @XmlElement(name = "UNIT")
            protected String unit;
            @XmlElement(name = "ENDDT", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar enddt;
            @XmlElement(name = "AMOUNT")
            protected BigDecimal amount;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "WAIVERFLAG")
            protected String waiverflag;

            /**
             * Obtiene el valor de la propiedad schtype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHTYPE() {
                return schtype;
            }

            /**
             * Define el valor de la propiedad schtype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHTYPE(String value) {
                this.schtype = value;
            }

            /**
             * Obtiene el valor de la propiedad schflag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHFLAG() {
                return schflag;
            }

            /**
             * Define el valor de la propiedad schflag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHFLAG(String value) {
                this.schflag = value;
            }

            /**
             * Obtiene el valor de la propiedad formula.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMULA() {
                return formula;
            }

            /**
             * Define el valor de la propiedad formula.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMULA(String value) {
                this.formula = value;
            }

            /**
             * Obtiene el valor de la propiedad firstduedt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getFIRSTDUEDT() {
                return firstduedt;
            }

            /**
             * Define el valor de la propiedad firstduedt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setFIRSTDUEDT(XMLGregorianCalendar value) {
                this.firstduedt = value;
            }

            /**
             * Obtiene el valor de la propiedad noofsch.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getNOOFSCH() {
                return noofsch;
            }

            /**
             * Define el valor de la propiedad noofsch.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setNOOFSCH(BigDecimal value) {
                this.noofsch = value;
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
             * Obtiene el valor de la propiedad unit.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUNIT() {
                return unit;
            }

            /**
             * Define el valor de la propiedad unit.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUNIT(String value) {
                this.unit = value;
            }

            /**
             * Obtiene el valor de la propiedad enddt.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getENDDT() {
                return enddt;
            }

            /**
             * Define el valor de la propiedad enddt.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setENDDT(XMLGregorianCalendar value) {
                this.enddt = value;
            }

            /**
             * Obtiene el valor de la propiedad amount.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMOUNT() {
                return amount;
            }

            /**
             * Define el valor de la propiedad amount.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMOUNT(BigDecimal value) {
                this.amount = value;
            }

            /**
             * Obtiene el valor de la propiedad capitalized.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCAPITALIZED() {
                return capitalized;
            }

            /**
             * Define el valor de la propiedad capitalized.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCAPITALIZED(String value) {
                this.capitalized = value;
            }

            /**
             * Obtiene el valor de la propiedad waiverflag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getWAIVERFLAG() {
                return waiverflag;
            }

            /**
             * Define el valor de la propiedad waiverflag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setWAIVERFLAG(String value) {
                this.waiverflag = value;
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
         *         <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ACCRAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTREADJUSTED" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="ISCAP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ISWAIVE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GRACEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SCHSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "duedate",
            "amtdue",
            "amtlcy",
            "amtsett",
            "emiamt",
            "accramt",
            "amtreadjusted",
            "iscap",
            "iswaive",
            "gracedays",
            "schstatus"
        })
        public static class SCHEDULE {

            @XmlElement(name = "DUEDATE", required = true)
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar duedate;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTLCY")
            protected BigDecimal amtlcy;
            @XmlElement(name = "AMTSETT")
            protected BigDecimal amtsett;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "ACCRAMT")
            protected BigDecimal accramt;
            @XmlElement(name = "AMTREADJUSTED")
            protected BigDecimal amtreadjusted;
            @XmlElement(name = "ISCAP")
            protected String iscap;
            @XmlElement(name = "ISWAIVE")
            protected String iswaive;
            @XmlElement(name = "GRACEDAYS")
            protected BigDecimal gracedays;
            @XmlElement(name = "SCHSTATUS")
            protected String schstatus;

            /**
             * Obtiene el valor de la propiedad duedate.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getDUEDATE() {
                return duedate;
            }

            /**
             * Define el valor de la propiedad duedate.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setDUEDATE(XMLGregorianCalendar value) {
                this.duedate = value;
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
             * Obtiene el valor de la propiedad amtsett.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETT() {
                return amtsett;
            }

            /**
             * Define el valor de la propiedad amtsett.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETT(BigDecimal value) {
                this.amtsett = value;
            }

            /**
             * Obtiene el valor de la propiedad emiamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMIAMT() {
                return emiamt;
            }

            /**
             * Define el valor de la propiedad emiamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMIAMT(BigDecimal value) {
                this.emiamt = value;
            }

            /**
             * Obtiene el valor de la propiedad accramt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getACCRAMT() {
                return accramt;
            }

            /**
             * Define el valor de la propiedad accramt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setACCRAMT(BigDecimal value) {
                this.accramt = value;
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
             * Obtiene el valor de la propiedad iscap.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getISCAP() {
                return iscap;
            }

            /**
             * Define el valor de la propiedad iscap.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setISCAP(String value) {
                this.iscap = value;
            }

            /**
             * Obtiene el valor de la propiedad iswaive.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getISWAIVE() {
                return iswaive;
            }

            /**
             * Define el valor de la propiedad iswaive.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setISWAIVE(String value) {
                this.iswaive = value;
            }

            /**
             * Obtiene el valor de la propiedad gracedays.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getGRACEDAYS() {
                return gracedays;
            }

            /**
             * Define el valor de la propiedad gracedays.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setGRACEDAYS(BigDecimal value) {
                this.gracedays = value;
            }

            /**
             * Obtiene el valor de la propiedad schstatus.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHSTATUS() {
                return schstatus;
            }

            /**
             * Define el valor de la propiedad schstatus.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHSTATUS(String value) {
                this.schstatus = value;
            }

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
     *         <element name="DUEDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="INSTLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="INSTLSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAIDSTATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAIDDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TOTAMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTAMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTEMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="OVERDUEDAYS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCHEDBYDUEDT" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="EMIAMTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="EXPECTEDBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "duedate",
        "instlno",
        "instlstatus",
        "paidstatus",
        "paiddt",
        "totamtdue",
        "totamtsett",
        "totemiamt",
        "overduedays",
        "schedbyduedt"
    })
    public static class COMPDETBYDUEDT {

        @XmlElement(name = "DUEDATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar duedate;
        @XmlElement(name = "INSTLNO")
        protected BigDecimal instlno;
        @XmlElement(name = "INSTLSTATUS")
        protected String instlstatus;
        @XmlElement(name = "PAIDSTATUS")
        protected String paidstatus;
        @XmlElement(name = "PAIDDT")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar paiddt;
        @XmlElement(name = "TOTAMTDUE")
        protected BigDecimal totamtdue;
        @XmlElement(name = "TOTAMTSETT")
        protected BigDecimal totamtsett;
        @XmlElement(name = "TOTEMIAMT")
        protected BigDecimal totemiamt;
        @XmlElement(name = "OVERDUEDAYS")
        protected BigDecimal overduedays;
        @XmlElement(name = "SCHEDBYDUEDT")
        protected List<QueryPMNTSchFullResponse.COMPDETBYDUEDT.SCHEDBYDUEDT> schedbyduedt;

        /**
         * Obtiene el valor de la propiedad duedate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDUEDATE() {
            return duedate;
        }

        /**
         * Define el valor de la propiedad duedate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDUEDATE(XMLGregorianCalendar value) {
            this.duedate = value;
        }

        /**
         * Obtiene el valor de la propiedad instlno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getINSTLNO() {
            return instlno;
        }

        /**
         * Define el valor de la propiedad instlno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setINSTLNO(BigDecimal value) {
            this.instlno = value;
        }

        /**
         * Obtiene el valor de la propiedad instlstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTLSTATUS() {
            return instlstatus;
        }

        /**
         * Define el valor de la propiedad instlstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTLSTATUS(String value) {
            this.instlstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad paidstatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAIDSTATUS() {
            return paidstatus;
        }

        /**
         * Define el valor de la propiedad paidstatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAIDSTATUS(String value) {
            this.paidstatus = value;
        }

        /**
         * Obtiene el valor de la propiedad paiddt.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPAIDDT() {
            return paiddt;
        }

        /**
         * Define el valor de la propiedad paiddt.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPAIDDT(XMLGregorianCalendar value) {
            this.paiddt = value;
        }

        /**
         * Obtiene el valor de la propiedad totamtdue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTDUE() {
            return totamtdue;
        }

        /**
         * Define el valor de la propiedad totamtdue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTDUE(BigDecimal value) {
            this.totamtdue = value;
        }

        /**
         * Obtiene el valor de la propiedad totamtsett.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTAMTSETT() {
            return totamtsett;
        }

        /**
         * Define el valor de la propiedad totamtsett.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTAMTSETT(BigDecimal value) {
            this.totamtsett = value;
        }

        /**
         * Obtiene el valor de la propiedad totemiamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTEMIAMT() {
            return totemiamt;
        }

        /**
         * Define el valor de la propiedad totemiamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTEMIAMT(BigDecimal value) {
            this.totemiamt = value;
        }

        /**
         * Obtiene el valor de la propiedad overduedays.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getOVERDUEDAYS() {
            return overduedays;
        }

        /**
         * Define el valor de la propiedad overduedays.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setOVERDUEDAYS(BigDecimal value) {
            this.overduedays = value;
        }

        /**
         * Gets the value of the schedbyduedt property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the schedbyduedt property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getSCHEDBYDUEDT().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryPMNTSchFullResponse.COMPDETBYDUEDT.SCHEDBYDUEDT }
         * 
         * 
         * @return
         *     The value of the schedbyduedt property.
         */
        public List<QueryPMNTSchFullResponse.COMPDETBYDUEDT.SCHEDBYDUEDT> getSCHEDBYDUEDT() {
            if (schedbyduedt == null) {
                schedbyduedt = new ArrayList<>();
            }
            return this.schedbyduedt;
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
         *         <element name="AMTDUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="AMTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="AMTSETT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="EMIAMTLCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="EXPECTEDBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "amtdue",
            "amtlcy",
            "amtsett",
            "emiamt",
            "emiamtlcy",
            "expectedbal"
        })
        public static class SCHEDBYDUEDT {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "AMTDUE")
            protected BigDecimal amtdue;
            @XmlElement(name = "AMTLCY")
            protected String amtlcy;
            @XmlElement(name = "AMTSETT")
            protected BigDecimal amtsett;
            @XmlElement(name = "EMIAMT")
            protected BigDecimal emiamt;
            @XmlElement(name = "EMIAMTLCY")
            protected String emiamtlcy;
            @XmlElement(name = "EXPECTEDBAL")
            protected BigDecimal expectedbal;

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
             *     {@link String }
             *     
             */
            public String getAMTLCY() {
                return amtlcy;
            }

            /**
             * Define el valor de la propiedad amtlcy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAMTLCY(String value) {
                this.amtlcy = value;
            }

            /**
             * Obtiene el valor de la propiedad amtsett.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getAMTSETT() {
                return amtsett;
            }

            /**
             * Define el valor de la propiedad amtsett.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setAMTSETT(BigDecimal value) {
                this.amtsett = value;
            }

            /**
             * Obtiene el valor de la propiedad emiamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEMIAMT() {
                return emiamt;
            }

            /**
             * Define el valor de la propiedad emiamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEMIAMT(BigDecimal value) {
                this.emiamt = value;
            }

            /**
             * Obtiene el valor de la propiedad emiamtlcy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEMIAMTLCY() {
                return emiamtlcy;
            }

            /**
             * Define el valor de la propiedad emiamtlcy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEMIAMTLCY(String value) {
                this.emiamtlcy = value;
            }

            /**
             * Obtiene el valor de la propiedad expectedbal.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getEXPECTEDBAL() {
                return expectedbal;
            }

            /**
             * Define el valor de la propiedad expectedbal.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setEXPECTEDBAL(BigDecimal value) {
                this.expectedbal = value;
            }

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
     *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date"/>
     *         <element name="UDEVALS" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "effdt",
        "udevals"
    })
    public static class UDEDET {

        @XmlElement(name = "EFFDT", required = true)
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar effdt;
        @XmlElement(name = "UDEVALS")
        protected List<QueryPMNTSchFullResponse.UDEDET.UDEVALS> udevals;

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

        /**
         * Gets the value of the udevals property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the udevals property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUDEVALS().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryPMNTSchFullResponse.UDEDET.UDEVALS }
         * 
         * 
         * @return
         *     The value of the udevals property.
         */
        public List<QueryPMNTSchFullResponse.UDEDET.UDEVALS> getUDEVALS() {
            if (udevals == null) {
                udevals = new ArrayList<>();
            }
            return this.udevals;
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
         *         <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="UDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RATETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CODEUSE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="RESOLVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "udeid",
            "udeval",
            "ratecd",
            "ratetyp",
            "codeuse",
            "resolval"
        })
        public static class UDEVALS {

            @XmlElement(name = "UDEID")
            protected String udeid;
            @XmlElement(name = "UDEVAL")
            protected BigDecimal udeval;
            @XmlElement(name = "RATECD")
            protected String ratecd;
            @XmlElement(name = "RATETYP")
            protected String ratetyp;
            @XmlElement(name = "CODEUSE")
            protected String codeuse;
            @XmlElement(name = "RESOLVAL")
            protected BigDecimal resolval;

            /**
             * Obtiene el valor de la propiedad udeid.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getUDEID() {
                return udeid;
            }

            /**
             * Define el valor de la propiedad udeid.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setUDEID(String value) {
                this.udeid = value;
            }

            /**
             * Obtiene el valor de la propiedad udeval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getUDEVAL() {
                return udeval;
            }

            /**
             * Define el valor de la propiedad udeval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setUDEVAL(BigDecimal value) {
                this.udeval = value;
            }

            /**
             * Obtiene el valor de la propiedad ratecd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATECD() {
                return ratecd;
            }

            /**
             * Define el valor de la propiedad ratecd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATECD(String value) {
                this.ratecd = value;
            }

            /**
             * Obtiene el valor de la propiedad ratetyp.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRATETYP() {
                return ratetyp;
            }

            /**
             * Define el valor de la propiedad ratetyp.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRATETYP(String value) {
                this.ratetyp = value;
            }

            /**
             * Obtiene el valor de la propiedad codeuse.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCODEUSE() {
                return codeuse;
            }

            /**
             * Define el valor de la propiedad codeuse.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCODEUSE(String value) {
                this.codeuse = value;
            }

            /**
             * Obtiene el valor de la propiedad resolval.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getRESOLVAL() {
                return resolval;
            }

            /**
             * Define el valor de la propiedad resolval.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setRESOLVAL(BigDecimal value) {
                this.resolval = value;
            }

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
     *         <element name="FLDNM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldnm",
        "fldval"
    })
    public static class UDFDETAILS {

        @XmlElement(name = "FLDNM")
        protected String fldnm;
        @XmlElement(name = "FLDVAL")
        protected String fldval;

        /**
         * Obtiene el valor de la propiedad fldnm.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDNM() {
            return fldnm;
        }

        /**
         * Define el valor de la propiedad fldnm.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDNM(String value) {
            this.fldnm = value;
        }

        /**
         * Obtiene el valor de la propiedad fldval.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDVAL() {
            return fldval;
        }

        /**
         * Define el valor de la propiedad fldval.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDVAL(String value) {
            this.fldval = value;
        }

    }

}
