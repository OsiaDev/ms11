
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para CustomerAccept-Query-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CustomerAccept-Query-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="APPLICANT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="APPLICANT_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENEF_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="BENEF_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONTRCT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PRODUCT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFERABLE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFERRED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFERRED_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="BRANCH_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AMEND_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CustomerAccept-Query-IO-Type", propOrder = {
    "applicantname",
    "applicantid",
    "benefid",
    "benefname",
    "contrctrefno",
    "producttype",
    "transferable",
    "transferred",
    "transferredamt",
    "branchcode",
    "amendtype",
    "modulecode"
})
public class CustomerAcceptQueryIOType {

    @XmlElement(name = "APPLICANT_NAME")
    protected String applicantname;
    @XmlElement(name = "APPLICANT_ID")
    protected String applicantid;
    @XmlElement(name = "BENEF_ID")
    protected String benefid;
    @XmlElement(name = "BENEF_NAME")
    protected String benefname;
    @XmlElement(name = "CONTRCT_REF_NO")
    protected String contrctrefno;
    @XmlElement(name = "PRODUCT_TYPE")
    protected String producttype;
    @XmlElement(name = "TRANSFERABLE")
    protected String transferable;
    @XmlElement(name = "TRANSFERRED")
    protected String transferred;
    @XmlElement(name = "TRANSFERRED_AMT")
    protected BigDecimal transferredamt;
    @XmlElement(name = "BRANCH_CODE")
    protected String branchcode;
    @XmlElement(name = "AMEND_TYPE")
    protected String amendtype;
    @XmlElement(name = "MODULE_CODE")
    protected String modulecode;

    /**
     * Obtiene el valor de la propiedad applicantname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPLICANTNAME() {
        return applicantname;
    }

    /**
     * Define el valor de la propiedad applicantname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPLICANTNAME(String value) {
        this.applicantname = value;
    }

    /**
     * Obtiene el valor de la propiedad applicantid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAPPLICANTID() {
        return applicantid;
    }

    /**
     * Define el valor de la propiedad applicantid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAPPLICANTID(String value) {
        this.applicantid = value;
    }

    /**
     * Obtiene el valor de la propiedad benefid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENEFID() {
        return benefid;
    }

    /**
     * Define el valor de la propiedad benefid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENEFID(String value) {
        this.benefid = value;
    }

    /**
     * Obtiene el valor de la propiedad benefname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBENEFNAME() {
        return benefname;
    }

    /**
     * Define el valor de la propiedad benefname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBENEFNAME(String value) {
        this.benefname = value;
    }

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
     * Obtiene el valor de la propiedad producttype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTTYPE() {
        return producttype;
    }

    /**
     * Define el valor de la propiedad producttype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTTYPE(String value) {
        this.producttype = value;
    }

    /**
     * Obtiene el valor de la propiedad transferable.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSFERABLE() {
        return transferable;
    }

    /**
     * Define el valor de la propiedad transferable.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSFERABLE(String value) {
        this.transferable = value;
    }

    /**
     * Obtiene el valor de la propiedad transferred.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSFERRED() {
        return transferred;
    }

    /**
     * Define el valor de la propiedad transferred.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSFERRED(String value) {
        this.transferred = value;
    }

    /**
     * Obtiene el valor de la propiedad transferredamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTRANSFERREDAMT() {
        return transferredamt;
    }

    /**
     * Define el valor de la propiedad transferredamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTRANSFERREDAMT(BigDecimal value) {
        this.transferredamt = value;
    }

    /**
     * Obtiene el valor de la propiedad branchcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRANCHCODE() {
        return branchcode;
    }

    /**
     * Define el valor de la propiedad branchcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRANCHCODE(String value) {
        this.branchcode = value;
    }

    /**
     * Obtiene el valor de la propiedad amendtype.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAMENDTYPE() {
        return amendtype;
    }

    /**
     * Define el valor de la propiedad amendtype.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAMENDTYPE(String value) {
        this.amendtype = value;
    }

    /**
     * Obtiene el valor de la propiedad modulecode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMODULECODE() {
        return modulecode;
    }

    /**
     * Define el valor de la propiedad modulecode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMODULECODE(String value) {
        this.modulecode = value;
    }

}
