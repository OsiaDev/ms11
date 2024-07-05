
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
 * <p>Clase Java para BCCTRLNK-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="BCCTRLNK-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="BILLREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Bcfx-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FX_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TFRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AVAILAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="BOTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUR_UTL_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *                   <element name="LINKED_FROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SEQUENCE_NO1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SOLDCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TOT_UTL_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Uicolumns" minOccurs="0">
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
@XmlType(name = "BCCTRLNK-Full-Type", propOrder = {
    "billrefno",
    "esn",
    "bcfxDetails",
    "uicolumns"
})
public class BCCTRLNKFullType {

    @XmlElement(name = "BILLREFNO")
    protected String billrefno;
    @XmlElement(name = "ESN")
    protected BigDecimal esn;
    @XmlElement(name = "Bcfx-Details")
    protected List<BCCTRLNKFullType.BcfxDetails> bcfxDetails;
    @XmlElement(name = "Uicolumns")
    protected BCCTRLNKFullType.Uicolumns uicolumns;

    /**
     * Obtiene el valor de la propiedad billrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBILLREFNO() {
        return billrefno;
    }

    /**
     * Define el valor de la propiedad billrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBILLREFNO(String value) {
        this.billrefno = value;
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
     * Gets the value of the bcfxDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the bcfxDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBcfxDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BCCTRLNKFullType.BcfxDetails }
     * 
     * 
     * @return
     *     The value of the bcfxDetails property.
     */
    public List<BCCTRLNKFullType.BcfxDetails> getBcfxDetails() {
        if (bcfxDetails == null) {
            bcfxDetails = new ArrayList<>();
        }
        return this.bcfxDetails;
    }

    /**
     * Obtiene el valor de la propiedad uicolumns.
     * 
     * @return
     *     possible object is
     *     {@link BCCTRLNKFullType.Uicolumns }
     *     
     */
    public BCCTRLNKFullType.Uicolumns getUicolumns() {
        return uicolumns;
    }

    /**
     * Define el valor de la propiedad uicolumns.
     * 
     * @param value
     *     allowed object is
     *     {@link BCCTRLNKFullType.Uicolumns }
     *     
     */
    public void setUicolumns(BCCTRLNKFullType.Uicolumns value) {
        this.uicolumns = value;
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
     *         <element name="FX_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKEDAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TFRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AVAILAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="BOTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUR_UTL_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
     *         <element name="LINKED_FROM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SEQUENCE_NO1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SOLDCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TOT_UTL_AMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "fxrefno",
        "linkedamt",
        "tfrate",
        "availamt",
        "botccy",
        "curutlamt",
        "date",
        "linkedfrom",
        "sequenceno1",
        "soldccy",
        "totutlamt"
    })
    public static class BcfxDetails {

        @XmlElement(name = "FX_REF_NO")
        protected String fxrefno;
        @XmlElement(name = "LINKEDAMT")
        protected BigDecimal linkedamt;
        @XmlElement(name = "TFRATE")
        protected BigDecimal tfrate;
        @XmlElement(name = "AVAILAMT")
        protected BigDecimal availamt;
        @XmlElement(name = "BOTCCY")
        protected String botccy;
        @XmlElement(name = "CUR_UTL_AMT")
        protected BigDecimal curutlamt;
        @XmlElement(name = "DATE")
        @XmlSchemaType(name = "date")
        protected XMLGregorianCalendar date;
        @XmlElement(name = "LINKED_FROM")
        protected String linkedfrom;
        @XmlElement(name = "SEQUENCE_NO1")
        protected BigDecimal sequenceno1;
        @XmlElement(name = "SOLDCCY")
        protected String soldccy;
        @XmlElement(name = "TOT_UTL_AMT")
        protected BigDecimal totutlamt;

        /**
         * Obtiene el valor de la propiedad fxrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFXREFNO() {
            return fxrefno;
        }

        /**
         * Define el valor de la propiedad fxrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFXREFNO(String value) {
            this.fxrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKEDAMT() {
            return linkedamt;
        }

        /**
         * Define el valor de la propiedad linkedamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKEDAMT(BigDecimal value) {
            this.linkedamt = value;
        }

        /**
         * Obtiene el valor de la propiedad tfrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTFRATE() {
            return tfrate;
        }

        /**
         * Define el valor de la propiedad tfrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTFRATE(BigDecimal value) {
            this.tfrate = value;
        }

        /**
         * Obtiene el valor de la propiedad availamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAVAILAMT() {
            return availamt;
        }

        /**
         * Define el valor de la propiedad availamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAVAILAMT(BigDecimal value) {
            this.availamt = value;
        }

        /**
         * Obtiene el valor de la propiedad botccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBOTCCY() {
            return botccy;
        }

        /**
         * Define el valor de la propiedad botccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBOTCCY(String value) {
            this.botccy = value;
        }

        /**
         * Obtiene el valor de la propiedad curutlamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCURUTLAMT() {
            return curutlamt;
        }

        /**
         * Define el valor de la propiedad curutlamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCURUTLAMT(BigDecimal value) {
            this.curutlamt = value;
        }

        /**
         * Obtiene el valor de la propiedad date.
         * 
         * @return
         *     possible object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public XMLGregorianCalendar getDATE() {
            return date;
        }

        /**
         * Define el valor de la propiedad date.
         * 
         * @param value
         *     allowed object is
         *     {@link XMLGregorianCalendar }
         *     
         */
        public void setDATE(XMLGregorianCalendar value) {
            this.date = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedfrom.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDFROM() {
            return linkedfrom;
        }

        /**
         * Define el valor de la propiedad linkedfrom.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDFROM(String value) {
            this.linkedfrom = value;
        }

        /**
         * Obtiene el valor de la propiedad sequenceno1.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSEQUENCENO1() {
            return sequenceno1;
        }

        /**
         * Define el valor de la propiedad sequenceno1.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSEQUENCENO1(BigDecimal value) {
            this.sequenceno1 = value;
        }

        /**
         * Obtiene el valor de la propiedad soldccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSOLDCCY() {
            return soldccy;
        }

        /**
         * Define el valor de la propiedad soldccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSOLDCCY(String value) {
            this.soldccy = value;
        }

        /**
         * Obtiene el valor de la propiedad totutlamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTUTLAMT() {
            return totutlamt;
        }

        /**
         * Define el valor de la propiedad totutlamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTUTLAMT(BigDecimal value) {
            this.totutlamt = value;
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
    public static class Uicolumns {


    }

}
