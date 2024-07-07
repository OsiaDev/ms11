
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
 * <p>Clase Java para LCIsuranceDet-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="LCIsuranceDet-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CUSTOMER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Insurance-List" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="INSURANCE_COMPANY_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPANY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_LINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_LINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_LINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRESS_LINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POLICY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POLICY_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="TELEPHONE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FAX_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POLICY_UTILIZED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="POLICY_COVER_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="POLICY_INSURANCE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TELEX" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAREHOUSE_ADDRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTOMER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "LCIsuranceDet-Full-Type", propOrder = {
    "customerid",
    "insuranceList"
})
public class LCIsuranceDetFullType {

    @XmlElement(name = "CUSTOMER_ID")
    protected String customerid;
    @XmlElement(name = "Insurance-List")
    protected List<LCIsuranceDetFullType.InsuranceList> insuranceList;

    /**
     * Obtiene el valor de la propiedad customerid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCUSTOMERID() {
        return customerid;
    }

    /**
     * Define el valor de la propiedad customerid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCUSTOMERID(String value) {
        this.customerid = value;
    }

    /**
     * Gets the value of the insuranceList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the insuranceList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getInsuranceList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link LCIsuranceDetFullType.InsuranceList }
     * 
     * 
     * @return
     *     The value of the insuranceList property.
     */
    public List<LCIsuranceDetFullType.InsuranceList> getInsuranceList() {
        if (insuranceList == null) {
            insuranceList = new ArrayList<>();
        }
        return this.insuranceList;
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
     *         <element name="INSURANCE_COMPANY_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPANY_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_LINE1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_LINE2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_LINE3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRESS_LINE4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POLICY_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POLICY_EXPIRY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="TELEPHONE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FAX_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POLICY_UTILIZED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="POLICY_COVER_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="POLICY_INSURANCE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TELEX" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAREHOUSE_ADDRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTOMER_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "insurancecompanycode",
        "companyname",
        "addressline1",
        "addressline2",
        "addressline3",
        "addressline4",
        "policyno",
        "policyexpirydate",
        "telephoneno",
        "faxno",
        "policyutilizedamount",
        "policycoverdate",
        "policyinsuranceamount",
        "telex",
        "warehouseaddress",
        "customerid"
    })
    public static class InsuranceList {

        @XmlElement(name = "INSURANCE_COMPANY_CODE")
        protected String insurancecompanycode;
        @XmlElement(name = "COMPANY_NAME")
        protected String companyname;
        @XmlElement(name = "ADDRESS_LINE1")
        protected String addressline1;
        @XmlElement(name = "ADDRESS_LINE2")
        protected String addressline2;
        @XmlElement(name = "ADDRESS_LINE3")
        protected String addressline3;
        @XmlElement(name = "ADDRESS_LINE4")
        protected String addressline4;
        @XmlElement(name = "POLICY_NO")
        protected String policyno;
        @XmlElement(name = "POLICY_EXPIRY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar policyexpirydate;
        @XmlElement(name = "TELEPHONE_NO")
        protected String telephoneno;
        @XmlElement(name = "FAX_NO")
        protected String faxno;
        @XmlElement(name = "POLICY_UTILIZED_AMOUNT")
        protected BigDecimal policyutilizedamount;
        @XmlElement(name = "POLICY_COVER_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar policycoverdate;
        @XmlElement(name = "POLICY_INSURANCE_AMOUNT")
        protected BigDecimal policyinsuranceamount;
        @XmlElement(name = "TELEX")
        protected String telex;
        @XmlElement(name = "WAREHOUSE_ADDRESS")
        protected String warehouseaddress;
        @XmlElement(name = "CUSTOMER_ID")
        protected String customerid;

        /**
         * Obtiene el valor de la propiedad insurancecompanycode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSURANCECOMPANYCODE() {
            return insurancecompanycode;
        }

        /**
         * Define el valor de la propiedad insurancecompanycode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSURANCECOMPANYCODE(String value) {
            this.insurancecompanycode = value;
        }

        /**
         * Obtiene el valor de la propiedad companyname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPANYNAME() {
            return companyname;
        }

        /**
         * Define el valor de la propiedad companyname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPANYNAME(String value) {
            this.companyname = value;
        }

        /**
         * Obtiene el valor de la propiedad addressline1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESSLINE1() {
            return addressline1;
        }

        /**
         * Define el valor de la propiedad addressline1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESSLINE1(String value) {
            this.addressline1 = value;
        }

        /**
         * Obtiene el valor de la propiedad addressline2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESSLINE2() {
            return addressline2;
        }

        /**
         * Define el valor de la propiedad addressline2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESSLINE2(String value) {
            this.addressline2 = value;
        }

        /**
         * Obtiene el valor de la propiedad addressline3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESSLINE3() {
            return addressline3;
        }

        /**
         * Define el valor de la propiedad addressline3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESSLINE3(String value) {
            this.addressline3 = value;
        }

        /**
         * Obtiene el valor de la propiedad addressline4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRESSLINE4() {
            return addressline4;
        }

        /**
         * Define el valor de la propiedad addressline4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRESSLINE4(String value) {
            this.addressline4 = value;
        }

        /**
         * Obtiene el valor de la propiedad policyno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPOLICYNO() {
            return policyno;
        }

        /**
         * Define el valor de la propiedad policyno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPOLICYNO(String value) {
            this.policyno = value;
        }

        /**
         * Obtiene el valor de la propiedad policyexpirydate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPOLICYEXPIRYDATE() {
            return policyexpirydate;
        }

        /**
         * Define el valor de la propiedad policyexpirydate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPOLICYEXPIRYDATE(XMLGregorianCalendar value) {
            this.policyexpirydate = value;
        }

        /**
         * Obtiene el valor de la propiedad telephoneno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTELEPHONENO() {
            return telephoneno;
        }

        /**
         * Define el valor de la propiedad telephoneno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTELEPHONENO(String value) {
            this.telephoneno = value;
        }

        /**
         * Obtiene el valor de la propiedad faxno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFAXNO() {
            return faxno;
        }

        /**
         * Define el valor de la propiedad faxno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFAXNO(String value) {
            this.faxno = value;
        }

        /**
         * Obtiene el valor de la propiedad policyutilizedamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPOLICYUTILIZEDAMOUNT() {
            return policyutilizedamount;
        }

        /**
         * Define el valor de la propiedad policyutilizedamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPOLICYUTILIZEDAMOUNT(BigDecimal value) {
            this.policyutilizedamount = value;
        }

        /**
         * Obtiene el valor de la propiedad policycoverdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getPOLICYCOVERDATE() {
            return policycoverdate;
        }

        /**
         * Define el valor de la propiedad policycoverdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setPOLICYCOVERDATE(XMLGregorianCalendar value) {
            this.policycoverdate = value;
        }

        /**
         * Obtiene el valor de la propiedad policyinsuranceamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPOLICYINSURANCEAMOUNT() {
            return policyinsuranceamount;
        }

        /**
         * Define el valor de la propiedad policyinsuranceamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPOLICYINSURANCEAMOUNT(BigDecimal value) {
            this.policyinsuranceamount = value;
        }

        /**
         * Obtiene el valor de la propiedad telex.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTELEX() {
            return telex;
        }

        /**
         * Define el valor de la propiedad telex.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTELEX(String value) {
            this.telex = value;
        }

        /**
         * Obtiene el valor de la propiedad warehouseaddress.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAREHOUSEADDRESS() {
            return warehouseaddress;
        }

        /**
         * Define el valor de la propiedad warehouseaddress.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAREHOUSEADDRESS(String value) {
            this.warehouseaddress = value;
        }

        /**
         * Obtiene el valor de la propiedad customerid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTOMERID() {
            return customerid;
        }

        /**
         * Define el valor de la propiedad customerid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTOMERID(String value) {
            this.customerid = value;
        }

    }

}
