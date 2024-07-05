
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
 * <p>Clase Java para ImportLic-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ImportLic-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CUSTOMER_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSUING_AUTHORITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LICENSE_CURRENCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EFFDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="EXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="IMPORT_LICENSE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Importlicense" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="IMPORT_LICENSE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LICENSE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="QUANTITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="UNIT_OF_MEASUREMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTOMER_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ImportLic-Full-Type", propOrder = {
    "customerno",
    "goodscode",
    "issuingauthority",
    "licensecurrency",
    "issdt",
    "effdt",
    "expdt",
    "importlicenseno",
    "importlicense"
})
public class ImportLicFullType {

    @XmlElement(name = "CUSTOMER_NO")
    protected String customerno;
    @XmlElement(name = "GOODS_CODE")
    protected String goodscode;
    @XmlElement(name = "ISSUING_AUTHORITY")
    protected String issuingauthority;
    @XmlElement(name = "LICENSE_CURRENCY")
    protected String licensecurrency;
    @XmlElement(name = "ISSDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar issdt;
    @XmlElement(name = "EFFDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar effdt;
    @XmlElement(name = "EXPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar expdt;
    @XmlElement(name = "IMPORT_LICENSE_NO")
    protected String importlicenseno;
    @XmlElement(name = "Importlicense")
    protected List<ImportLicFullType.Importlicense> importlicense;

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
     * Obtiene el valor de la propiedad goodscode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGOODSCODE() {
        return goodscode;
    }

    /**
     * Define el valor de la propiedad goodscode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGOODSCODE(String value) {
        this.goodscode = value;
    }

    /**
     * Obtiene el valor de la propiedad issuingauthority.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getISSUINGAUTHORITY() {
        return issuingauthority;
    }

    /**
     * Define el valor de la propiedad issuingauthority.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setISSUINGAUTHORITY(String value) {
        this.issuingauthority = value;
    }

    /**
     * Obtiene el valor de la propiedad licensecurrency.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLICENSECURRENCY() {
        return licensecurrency;
    }

    /**
     * Define el valor de la propiedad licensecurrency.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLICENSECURRENCY(String value) {
        this.licensecurrency = value;
    }

    /**
     * Obtiene el valor de la propiedad issdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getISSDT() {
        return issdt;
    }

    /**
     * Define el valor de la propiedad issdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setISSDT(XMLGregorianCalendar value) {
        this.issdt = value;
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

    /**
     * Obtiene el valor de la propiedad expdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getEXPDT() {
        return expdt;
    }

    /**
     * Define el valor de la propiedad expdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setEXPDT(XMLGregorianCalendar value) {
        this.expdt = value;
    }

    /**
     * Obtiene el valor de la propiedad importlicenseno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIMPORTLICENSENO() {
        return importlicenseno;
    }

    /**
     * Define el valor de la propiedad importlicenseno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIMPORTLICENSENO(String value) {
        this.importlicenseno = value;
    }

    /**
     * Gets the value of the importlicense property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the importlicense property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getImportlicense().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ImportLicFullType.Importlicense }
     * 
     * 
     * @return
     *     The value of the importlicense property.
     */
    public List<ImportLicFullType.Importlicense> getImportlicense() {
        if (importlicense == null) {
            importlicense = new ArrayList<>();
        }
        return this.importlicense;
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
     *         <element name="IMPORT_LICENSE_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LICENSE_AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="QUANTITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE_PER_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="UNIT_OF_MEASUREMENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTOMER_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="GOODS_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "importlicenseno",
        "licenseamount",
        "quantity",
        "rateperunit",
        "unitofmeasurement",
        "customerno",
        "goodscode"
    })
    public static class Importlicense {

        @XmlElement(name = "IMPORT_LICENSE_NO")
        protected String importlicenseno;
        @XmlElement(name = "LICENSE_AMOUNT")
        protected BigDecimal licenseamount;
        @XmlElement(name = "QUANTITY")
        protected BigDecimal quantity;
        @XmlElement(name = "RATE_PER_UNIT")
        protected BigDecimal rateperunit;
        @XmlElement(name = "UNIT_OF_MEASUREMENT")
        protected String unitofmeasurement;
        @XmlElement(name = "CUSTOMER_NO")
        protected String customerno;
        @XmlElement(name = "GOODS_CODE")
        protected String goodscode;

        /**
         * Obtiene el valor de la propiedad importlicenseno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIMPORTLICENSENO() {
            return importlicenseno;
        }

        /**
         * Define el valor de la propiedad importlicenseno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIMPORTLICENSENO(String value) {
            this.importlicenseno = value;
        }

        /**
         * Obtiene el valor de la propiedad licenseamount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLICENSEAMOUNT() {
            return licenseamount;
        }

        /**
         * Define el valor de la propiedad licenseamount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLICENSEAMOUNT(BigDecimal value) {
            this.licenseamount = value;
        }

        /**
         * Obtiene el valor de la propiedad quantity.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getQUANTITY() {
            return quantity;
        }

        /**
         * Define el valor de la propiedad quantity.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setQUANTITY(BigDecimal value) {
            this.quantity = value;
        }

        /**
         * Obtiene el valor de la propiedad rateperunit.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRATEPERUNIT() {
            return rateperunit;
        }

        /**
         * Define el valor de la propiedad rateperunit.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRATEPERUNIT(BigDecimal value) {
            this.rateperunit = value;
        }

        /**
         * Obtiene el valor de la propiedad unitofmeasurement.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUNITOFMEASUREMENT() {
            return unitofmeasurement;
        }

        /**
         * Define el valor de la propiedad unitofmeasurement.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUNITOFMEASUREMENT(String value) {
            this.unitofmeasurement = value;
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
         * Obtiene el valor de la propiedad goodscode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGOODSCODE() {
            return goodscode;
        }

        /**
         * Define el valor de la propiedad goodscode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGOODSCODE(String value) {
            this.goodscode = value;
        }

    }

}
