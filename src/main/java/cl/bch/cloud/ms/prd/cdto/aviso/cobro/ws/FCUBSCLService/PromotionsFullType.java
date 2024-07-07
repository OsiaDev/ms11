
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
 * <p>Clase Java para Promotions-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Promotions-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="PROMOTION_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="PROMOTION_START_DATE" type="{http://www.w3.org/2001/XMLSchema}date"/>
 *         <element name="PROMOTION_END_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="MINTENR" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="MAXTENR" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="STDTENOR" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="TENORUNT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MINLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="MAXLNAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MODULE_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CHECKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Cltms-Promotion-Holiday-Perds" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="HOLPERD" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Cltms-Promotion-Ude-Values" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAXUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MINUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Cltms-Promotion-Components" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHAR_FIELD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHAR_FIELD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MAIN_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPONENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHAR_FIELD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Cltms-Promotion-Schedules" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="STARTREFERNCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                             <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="NO_OF_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                             <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *         <element name="Cltm-Promotion-Master-Custom" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="APP_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AVL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTOMER_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FIRST_INST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="GRACE_PERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="GRACE_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINE_CD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINE_SERIAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MATURITY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="UTILISED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PROMOTION_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="UDFDETAILS" type="{http://fcubs.ofss.com/service/FCUBSCLService}UDFDETAILSType2" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Promotions-Full-Type", propOrder = {
    "promotioncode",
    "promotiondesc",
    "promotionstartdate",
    "promotionenddate",
    "mintenr",
    "maxtenr",
    "stdtenor",
    "tenorunt",
    "minlnamt",
    "maxlnamt",
    "productcode",
    "modulecode",
    "maker",
    "makerstamp",
    "checker",
    "checkerstamp",
    "modno",
    "txnstat",
    "authstat",
    "cltmsPromotionHolidayPerds",
    "cltmsPromotionUdeValues",
    "cltmsPromotionComponents",
    "cltmPromotionMasterCustom",
    "udfdetails"
})
public class PromotionsFullType {

    @XmlElement(name = "PROMOTION_CODE", required = true)
    protected String promotioncode;
    @XmlElement(name = "PROMOTION_DESC")
    protected String promotiondesc;
    @XmlElement(name = "PROMOTION_START_DATE", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar promotionstartdate;
    @XmlElement(name = "PROMOTION_END_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar promotionenddate;
    @XmlElement(name = "MINTENR", required = true)
    protected BigDecimal mintenr;
    @XmlElement(name = "MAXTENR", required = true)
    protected BigDecimal maxtenr;
    @XmlElement(name = "STDTENOR", required = true)
    protected BigDecimal stdtenor;
    @XmlElement(name = "TENORUNT", required = true)
    protected String tenorunt;
    @XmlElement(name = "MINLNAMT")
    protected BigDecimal minlnamt;
    @XmlElement(name = "MAXLNAMT")
    protected BigDecimal maxlnamt;
    @XmlElement(name = "PRODUCT_CODE", required = true)
    protected String productcode;
    @XmlElement(name = "MODULE_CODE", required = true)
    protected String modulecode;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "CHECKER")
    protected String checker;
    @XmlElement(name = "CHECKERSTAMP")
    protected String checkerstamp;
    @XmlElement(name = "MODNO")
    protected BigDecimal modno;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "Cltms-Promotion-Holiday-Perds")
    protected List<PromotionsFullType.CltmsPromotionHolidayPerds> cltmsPromotionHolidayPerds;
    @XmlElement(name = "Cltms-Promotion-Ude-Values")
    protected List<PromotionsFullType.CltmsPromotionUdeValues> cltmsPromotionUdeValues;
    @XmlElement(name = "Cltms-Promotion-Components")
    protected List<PromotionsFullType.CltmsPromotionComponents> cltmsPromotionComponents;
    @XmlElement(name = "Cltm-Promotion-Master-Custom")
    protected PromotionsFullType.CltmPromotionMasterCustom cltmPromotionMasterCustom;
    @XmlElement(name = "UDFDETAILS")
    protected List<UDFDETAILSType2> udfdetails;

    /**
     * Obtiene el valor de la propiedad promotioncode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROMOTIONCODE() {
        return promotioncode;
    }

    /**
     * Define el valor de la propiedad promotioncode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROMOTIONCODE(String value) {
        this.promotioncode = value;
    }

    /**
     * Obtiene el valor de la propiedad promotiondesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPROMOTIONDESC() {
        return promotiondesc;
    }

    /**
     * Define el valor de la propiedad promotiondesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPROMOTIONDESC(String value) {
        this.promotiondesc = value;
    }

    /**
     * Obtiene el valor de la propiedad promotionstartdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPROMOTIONSTARTDATE() {
        return promotionstartdate;
    }

    /**
     * Define el valor de la propiedad promotionstartdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPROMOTIONSTARTDATE(XMLGregorianCalendar value) {
        this.promotionstartdate = value;
    }

    /**
     * Obtiene el valor de la propiedad promotionenddate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getPROMOTIONENDDATE() {
        return promotionenddate;
    }

    /**
     * Define el valor de la propiedad promotionenddate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setPROMOTIONENDDATE(XMLGregorianCalendar value) {
        this.promotionenddate = value;
    }

    /**
     * Obtiene el valor de la propiedad mintenr.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINTENR() {
        return mintenr;
    }

    /**
     * Define el valor de la propiedad mintenr.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINTENR(BigDecimal value) {
        this.mintenr = value;
    }

    /**
     * Obtiene el valor de la propiedad maxtenr.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXTENR() {
        return maxtenr;
    }

    /**
     * Define el valor de la propiedad maxtenr.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXTENR(BigDecimal value) {
        this.maxtenr = value;
    }

    /**
     * Obtiene el valor de la propiedad stdtenor.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSTDTENOR() {
        return stdtenor;
    }

    /**
     * Define el valor de la propiedad stdtenor.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSTDTENOR(BigDecimal value) {
        this.stdtenor = value;
    }

    /**
     * Obtiene el valor de la propiedad tenorunt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTENORUNT() {
        return tenorunt;
    }

    /**
     * Define el valor de la propiedad tenorunt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTENORUNT(String value) {
        this.tenorunt = value;
    }

    /**
     * Obtiene el valor de la propiedad minlnamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMINLNAMT() {
        return minlnamt;
    }

    /**
     * Define el valor de la propiedad minlnamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMINLNAMT(BigDecimal value) {
        this.minlnamt = value;
    }

    /**
     * Obtiene el valor de la propiedad maxlnamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMAXLNAMT() {
        return maxlnamt;
    }

    /**
     * Define el valor de la propiedad maxlnamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMAXLNAMT(BigDecimal value) {
        this.maxlnamt = value;
    }

    /**
     * Obtiene el valor de la propiedad productcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTCODE() {
        return productcode;
    }

    /**
     * Define el valor de la propiedad productcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTCODE(String value) {
        this.productcode = value;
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

    /**
     * Obtiene el valor de la propiedad maker.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKER() {
        return maker;
    }

    /**
     * Define el valor de la propiedad maker.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKER(String value) {
        this.maker = value;
    }

    /**
     * Obtiene el valor de la propiedad makerstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERSTAMP() {
        return makerstamp;
    }

    /**
     * Define el valor de la propiedad makerstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERSTAMP(String value) {
        this.makerstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad checker.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKER() {
        return checker;
    }

    /**
     * Define el valor de la propiedad checker.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKER(String value) {
        this.checker = value;
    }

    /**
     * Obtiene el valor de la propiedad checkerstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCHECKERSTAMP() {
        return checkerstamp;
    }

    /**
     * Define el valor de la propiedad checkerstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCHECKERSTAMP(String value) {
        this.checkerstamp = value;
    }

    /**
     * Obtiene el valor de la propiedad modno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getMODNO() {
        return modno;
    }

    /**
     * Define el valor de la propiedad modno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setMODNO(BigDecimal value) {
        this.modno = value;
    }

    /**
     * Obtiene el valor de la propiedad txnstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNSTAT() {
        return txnstat;
    }

    /**
     * Define el valor de la propiedad txnstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNSTAT(String value) {
        this.txnstat = value;
    }

    /**
     * Obtiene el valor de la propiedad authstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTAT() {
        return authstat;
    }

    /**
     * Define el valor de la propiedad authstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTAT(String value) {
        this.authstat = value;
    }

    /**
     * Gets the value of the cltmsPromotionHolidayPerds property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cltmsPromotionHolidayPerds property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCltmsPromotionHolidayPerds().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PromotionsFullType.CltmsPromotionHolidayPerds }
     * 
     * 
     * @return
     *     The value of the cltmsPromotionHolidayPerds property.
     */
    public List<PromotionsFullType.CltmsPromotionHolidayPerds> getCltmsPromotionHolidayPerds() {
        if (cltmsPromotionHolidayPerds == null) {
            cltmsPromotionHolidayPerds = new ArrayList<>();
        }
        return this.cltmsPromotionHolidayPerds;
    }

    /**
     * Gets the value of the cltmsPromotionUdeValues property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cltmsPromotionUdeValues property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCltmsPromotionUdeValues().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PromotionsFullType.CltmsPromotionUdeValues }
     * 
     * 
     * @return
     *     The value of the cltmsPromotionUdeValues property.
     */
    public List<PromotionsFullType.CltmsPromotionUdeValues> getCltmsPromotionUdeValues() {
        if (cltmsPromotionUdeValues == null) {
            cltmsPromotionUdeValues = new ArrayList<>();
        }
        return this.cltmsPromotionUdeValues;
    }

    /**
     * Gets the value of the cltmsPromotionComponents property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the cltmsPromotionComponents property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCltmsPromotionComponents().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PromotionsFullType.CltmsPromotionComponents }
     * 
     * 
     * @return
     *     The value of the cltmsPromotionComponents property.
     */
    public List<PromotionsFullType.CltmsPromotionComponents> getCltmsPromotionComponents() {
        if (cltmsPromotionComponents == null) {
            cltmsPromotionComponents = new ArrayList<>();
        }
        return this.cltmsPromotionComponents;
    }

    /**
     * Obtiene el valor de la propiedad cltmPromotionMasterCustom.
     * 
     * @return
     *     possible object is
     *     {@link PromotionsFullType.CltmPromotionMasterCustom }
     *     
     */
    public PromotionsFullType.CltmPromotionMasterCustom getCltmPromotionMasterCustom() {
        return cltmPromotionMasterCustom;
    }

    /**
     * Define el valor de la propiedad cltmPromotionMasterCustom.
     * 
     * @param value
     *     allowed object is
     *     {@link PromotionsFullType.CltmPromotionMasterCustom }
     *     
     */
    public void setCltmPromotionMasterCustom(PromotionsFullType.CltmPromotionMasterCustom value) {
        this.cltmPromotionMasterCustom = value;
    }

    /**
     * Gets the value of the udfdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udfdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDFDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link UDFDETAILSType2 }
     * 
     * 
     * @return
     *     The value of the udfdetails property.
     */
    public List<UDFDETAILSType2> getUDFDETAILS() {
        if (udfdetails == null) {
            udfdetails = new ArrayList<>();
        }
        return this.udfdetails;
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
     *         <element name="APP_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AVL_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTOMER_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FIRST_INST_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="GRACE_PERIOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="GRACE_UNIT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINE_CD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINE_SERIAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MATURITY_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="UTILISED_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PROMOTION_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "appamount",
        "avlamount",
        "currency",
        "customerno",
        "firstinstdate",
        "graceperiod",
        "graceunit",
        "linecd",
        "lineserial",
        "maturitydate",
        "utilisedamount",
        "promotiontype"
    })
    public static class CltmPromotionMasterCustom {

        @XmlElement(name = "APP_AMOUNT")
        protected BigDecimal appamount;
        @XmlElement(name = "AVL_AMOUNT")
        protected BigDecimal avlamount;
        @XmlElement(name = "CURRENCY")
        protected String currency;
        @XmlElement(name = "CUSTOMER_NO")
        protected String customerno;
        @XmlElement(name = "FIRST_INST_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar firstinstdate;
        @XmlElement(name = "GRACE_PERIOD")
        protected BigDecimal graceperiod;
        @XmlElement(name = "GRACE_UNIT")
        protected String graceunit;
        @XmlElement(name = "LINE_CD")
        protected String linecd;
        @XmlElement(name = "LINE_SERIAL")
        protected BigDecimal lineserial;
        @XmlElement(name = "MATURITY_DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar maturitydate;
        @XmlElement(name = "UTILISED_AMOUNT")
        protected BigDecimal utilisedamount;
        @XmlElement(name = "PROMOTION_TYPE")
        protected String promotiontype;

        /**
         * Obtiene el valor de la propiedad appamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAPPAMOUNT() {
            return appamount;
        }

        /**
         * Define el valor de la propiedad appamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAPPAMOUNT(BigDecimal value) {
            this.appamount = value;
        }

        /**
         * Obtiene el valor de la propiedad avlamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAVLAMOUNT() {
            return avlamount;
        }

        /**
         * Define el valor de la propiedad avlamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAVLAMOUNT(BigDecimal value) {
            this.avlamount = value;
        }

        /**
         * Obtiene el valor de la propiedad currency.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCURRENCY() {
            return currency;
        }

        /**
         * Define el valor de la propiedad currency.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCURRENCY(String value) {
            this.currency = value;
        }

        /**
         * Obtiene el valor de la propiedad customerno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTOMERNO() {
            return customerno;
        }

        /**
         * Define el valor de la propiedad customerno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTOMERNO(String value) {
            this.customerno = value;
        }

        /**
         * Obtiene el valor de la propiedad firstinstdate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getFIRSTINSTDATE() {
            return firstinstdate;
        }

        /**
         * Define el valor de la propiedad firstinstdate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setFIRSTINSTDATE(XMLGregorianCalendar value) {
            this.firstinstdate = value;
        }

        /**
         * Obtiene el valor de la propiedad graceperiod.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getGRACEPERIOD() {
            return graceperiod;
        }

        /**
         * Define el valor de la propiedad graceperiod.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setGRACEPERIOD(BigDecimal value) {
            this.graceperiod = value;
        }

        /**
         * Obtiene el valor de la propiedad graceunit.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGRACEUNIT() {
            return graceunit;
        }

        /**
         * Define el valor de la propiedad graceunit.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGRACEUNIT(String value) {
            this.graceunit = value;
        }

        /**
         * Obtiene el valor de la propiedad linecd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINECD() {
            return linecd;
        }

        /**
         * Define el valor de la propiedad linecd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINECD(String value) {
            this.linecd = value;
        }

        /**
         * Obtiene el valor de la propiedad lineserial.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINESERIAL() {
            return lineserial;
        }

        /**
         * Define el valor de la propiedad lineserial.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINESERIAL(BigDecimal value) {
            this.lineserial = value;
        }

        /**
         * Obtiene el valor de la propiedad maturitydate.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getMATURITYDATE() {
            return maturitydate;
        }

        /**
         * Define el valor de la propiedad maturitydate.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setMATURITYDATE(XMLGregorianCalendar value) {
            this.maturitydate = value;
        }

        /**
         * Obtiene el valor de la propiedad utilisedamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUTILISEDAMOUNT() {
            return utilisedamount;
        }

        /**
         * Define el valor de la propiedad utilisedamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUTILISEDAMOUNT(BigDecimal value) {
            this.utilisedamount = value;
        }

        /**
         * Obtiene el valor de la propiedad promotiontype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROMOTIONTYPE() {
            return promotiontype;
        }

        /**
         * Define el valor de la propiedad promotiontype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROMOTIONTYPE(String value) {
            this.promotiontype = value;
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
     *         <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHAR_FIELD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHAR_FIELD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MAIN_COMPONENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPONENT_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHAR_FIELD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Cltms-Promotion-Schedules" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="STARTREFERNCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *                   <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="NO_OF_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *                   <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "componentname",
        "charfield1",
        "charfield2",
        "maincomponent",
        "componenttype",
        "charfield5",
        "cltmsPromotionSchedules"
    })
    public static class CltmsPromotionComponents {

        @XmlElement(name = "COMPONENT_NAME")
        protected String componentname;
        @XmlElement(name = "CHAR_FIELD1")
        protected String charfield1;
        @XmlElement(name = "CHAR_FIELD2")
        protected String charfield2;
        @XmlElement(name = "MAIN_COMPONENT")
        protected String maincomponent;
        @XmlElement(name = "COMPONENT_TYPE")
        protected String componenttype;
        @XmlElement(name = "CHAR_FIELD5")
        protected String charfield5;
        @XmlElement(name = "Cltms-Promotion-Schedules")
        protected List<PromotionsFullType.CltmsPromotionComponents.CltmsPromotionSchedules> cltmsPromotionSchedules;

        /**
         * Obtiene el valor de la propiedad componentname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONENTNAME() {
            return componentname;
        }

        /**
         * Define el valor de la propiedad componentname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONENTNAME(String value) {
            this.componentname = value;
        }

        /**
         * Obtiene el valor de la propiedad charfield1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARFIELD1() {
            return charfield1;
        }

        /**
         * Define el valor de la propiedad charfield1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARFIELD1(String value) {
            this.charfield1 = value;
        }

        /**
         * Obtiene el valor de la propiedad charfield2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARFIELD2() {
            return charfield2;
        }

        /**
         * Define el valor de la propiedad charfield2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARFIELD2(String value) {
            this.charfield2 = value;
        }

        /**
         * Obtiene el valor de la propiedad maincomponent.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMAINCOMPONENT() {
            return maincomponent;
        }

        /**
         * Define el valor de la propiedad maincomponent.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMAINCOMPONENT(String value) {
            this.maincomponent = value;
        }

        /**
         * Obtiene el valor de la propiedad componenttype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPONENTTYPE() {
            return componenttype;
        }

        /**
         * Define el valor de la propiedad componenttype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPONENTTYPE(String value) {
            this.componenttype = value;
        }

        /**
         * Obtiene el valor de la propiedad charfield5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHARFIELD5() {
            return charfield5;
        }

        /**
         * Define el valor de la propiedad charfield5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHARFIELD5(String value) {
            this.charfield5 = value;
        }

        /**
         * Gets the value of the cltmsPromotionSchedules property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the cltmsPromotionSchedules property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCltmsPromotionSchedules().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link PromotionsFullType.CltmsPromotionComponents.CltmsPromotionSchedules }
         * 
         * 
         * @return
         *     The value of the cltmsPromotionSchedules property.
         */
        public List<PromotionsFullType.CltmsPromotionComponents.CltmsPromotionSchedules> getCltmsPromotionSchedules() {
            if (cltmsPromotionSchedules == null) {
                cltmsPromotionSchedules = new ArrayList<>();
            }
            return this.cltmsPromotionSchedules;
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
         *         <element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="COMPONENT_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SCHEDULE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="STARTREFERNCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FREQUENCY" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
         *         <element name="FREQUENCYUNIT" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="STARTDAY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="START_DATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="START_MONTH" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="NO_OF_SCHEDULES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
         *         <element name="SCHEDULE_FLAG" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         <element name="CAPITALIZED" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FORMULA_NAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "promotioncode",
            "componentname",
            "scheduletype",
            "startrefernce",
            "frequency",
            "frequencyunit",
            "startday",
            "startdate",
            "startmonth",
            "noofschedules",
            "seqno",
            "scheduleflag",
            "capitalized",
            "productcode",
            "formulaname"
        })
        public static class CltmsPromotionSchedules {

            @XmlElement(name = "PROMOTION_CODE")
            protected String promotioncode;
            @XmlElement(name = "COMPONENT_NAME")
            protected String componentname;
            @XmlElement(name = "SCHEDULE_TYPE", required = true)
            protected String scheduletype;
            @XmlElement(name = "STARTREFERNCE")
            protected String startrefernce;
            @XmlElement(name = "FREQUENCY", required = true)
            protected BigDecimal frequency;
            @XmlElement(name = "FREQUENCYUNIT", required = true)
            protected String frequencyunit;
            @XmlElement(name = "STARTDAY")
            protected String startday;
            @XmlElement(name = "START_DATE")
            protected BigDecimal startdate;
            @XmlElement(name = "START_MONTH")
            protected BigDecimal startmonth;
            @XmlElement(name = "NO_OF_SCHEDULES")
            protected BigDecimal noofschedules;
            @XmlElement(name = "SEQ_NO", required = true)
            protected BigDecimal seqno;
            @XmlElement(name = "SCHEDULE_FLAG", required = true)
            protected String scheduleflag;
            @XmlElement(name = "CAPITALIZED")
            protected String capitalized;
            @XmlElement(name = "PRODUCT_CODE")
            protected String productcode;
            @XmlElement(name = "FORMULA_NAME")
            protected String formulaname;

            /**
             * Obtiene el valor de la propiedad promotioncode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPROMOTIONCODE() {
                return promotioncode;
            }

            /**
             * Define el valor de la propiedad promotioncode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPROMOTIONCODE(String value) {
                this.promotioncode = value;
            }

            /**
             * Obtiene el valor de la propiedad componentname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPONENTNAME() {
                return componentname;
            }

            /**
             * Define el valor de la propiedad componentname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPONENTNAME(String value) {
                this.componentname = value;
            }

            /**
             * Obtiene el valor de la propiedad scheduletype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHEDULETYPE() {
                return scheduletype;
            }

            /**
             * Define el valor de la propiedad scheduletype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHEDULETYPE(String value) {
                this.scheduletype = value;
            }

            /**
             * Obtiene el valor de la propiedad startrefernce.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTARTREFERNCE() {
                return startrefernce;
            }

            /**
             * Define el valor de la propiedad startrefernce.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTARTREFERNCE(String value) {
                this.startrefernce = value;
            }

            /**
             * Obtiene el valor de la propiedad frequency.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFREQUENCY() {
                return frequency;
            }

            /**
             * Define el valor de la propiedad frequency.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFREQUENCY(BigDecimal value) {
                this.frequency = value;
            }

            /**
             * Obtiene el valor de la propiedad frequencyunit.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFREQUENCYUNIT() {
                return frequencyunit;
            }

            /**
             * Define el valor de la propiedad frequencyunit.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFREQUENCYUNIT(String value) {
                this.frequencyunit = value;
            }

            /**
             * Obtiene el valor de la propiedad startday.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTARTDAY() {
                return startday;
            }

            /**
             * Define el valor de la propiedad startday.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTARTDAY(String value) {
                this.startday = value;
            }

            /**
             * Obtiene el valor de la propiedad startdate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSTARTDATE() {
                return startdate;
            }

            /**
             * Define el valor de la propiedad startdate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSTARTDATE(BigDecimal value) {
                this.startdate = value;
            }

            /**
             * Obtiene el valor de la propiedad startmonth.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSTARTMONTH() {
                return startmonth;
            }

            /**
             * Define el valor de la propiedad startmonth.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSTARTMONTH(BigDecimal value) {
                this.startmonth = value;
            }

            /**
             * Obtiene el valor de la propiedad noofschedules.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getNOOFSCHEDULES() {
                return noofschedules;
            }

            /**
             * Define el valor de la propiedad noofschedules.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setNOOFSCHEDULES(BigDecimal value) {
                this.noofschedules = value;
            }

            /**
             * Obtiene el valor de la propiedad seqno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSEQNO() {
                return seqno;
            }

            /**
             * Define el valor de la propiedad seqno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSEQNO(BigDecimal value) {
                this.seqno = value;
            }

            /**
             * Obtiene el valor de la propiedad scheduleflag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSCHEDULEFLAG() {
                return scheduleflag;
            }

            /**
             * Define el valor de la propiedad scheduleflag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSCHEDULEFLAG(String value) {
                this.scheduleflag = value;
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
             * Obtiene el valor de la propiedad productcode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPRODUCTCODE() {
                return productcode;
            }

            /**
             * Define el valor de la propiedad productcode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPRODUCTCODE(String value) {
                this.productcode = value;
            }

            /**
             * Obtiene el valor de la propiedad formulaname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFORMULANAME() {
                return formulaname;
            }

            /**
             * Define el valor de la propiedad formulaname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFORMULANAME(String value) {
                this.formulaname = value;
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
     *         <element name="HOLPERD" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "holperd",
        "productcode"
    })
    public static class CltmsPromotionHolidayPerds {

        @XmlElement(name = "HOLPERD", required = true)
        protected String holperd;
        @XmlElement(name = "PRODUCT_CODE")
        protected String productcode;

        /**
         * Obtiene el valor de la propiedad holperd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getHOLPERD() {
            return holperd;
        }

        /**
         * Define el valor de la propiedad holperd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setHOLPERD(String value) {
            this.holperd = value;
        }

        /**
         * Obtiene el valor de la propiedad productcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODUCTCODE() {
            return productcode;
        }

        /**
         * Define el valor de la propiedad productcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODUCTCODE(String value) {
            this.productcode = value;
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
     *         <element name="PROMOTION_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDEVALUE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAXUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MINUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "promotioncode",
        "udeid",
        "udevalue",
        "maxudeval",
        "minudeval",
        "productcode"
    })
    public static class CltmsPromotionUdeValues {

        @XmlElement(name = "PROMOTION_CODE")
        protected String promotioncode;
        @XmlElement(name = "UDEID")
        protected String udeid;
        @XmlElement(name = "UDEVALUE")
        protected BigDecimal udevalue;
        @XmlElement(name = "MAXUDEVAL")
        protected BigDecimal maxudeval;
        @XmlElement(name = "MINUDEVAL")
        protected BigDecimal minudeval;
        @XmlElement(name = "PRODUCT_CODE")
        protected String productcode;

        /**
         * Obtiene el valor de la propiedad promotioncode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPROMOTIONCODE() {
            return promotioncode;
        }

        /**
         * Define el valor de la propiedad promotioncode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPROMOTIONCODE(String value) {
            this.promotioncode = value;
        }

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
         * Obtiene el valor de la propiedad udevalue.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getUDEVALUE() {
            return udevalue;
        }

        /**
         * Define el valor de la propiedad udevalue.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setUDEVALUE(BigDecimal value) {
            this.udevalue = value;
        }

        /**
         * Obtiene el valor de la propiedad maxudeval.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMAXUDEVAL() {
            return maxudeval;
        }

        /**
         * Define el valor de la propiedad maxudeval.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMAXUDEVAL(BigDecimal value) {
            this.maxudeval = value;
        }

        /**
         * Obtiene el valor de la propiedad minudeval.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getMINUDEVAL() {
            return minudeval;
        }

        /**
         * Define el valor de la propiedad minudeval.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setMINUDEVAL(BigDecimal value) {
            this.minudeval = value;
        }

        /**
         * Obtiene el valor de la propiedad productcode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRODUCTCODE() {
            return productcode;
        }

        /**
         * Define el valor de la propiedad productcode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRODUCTCODE(String value) {
            this.productcode = value;
        }

    }

}
