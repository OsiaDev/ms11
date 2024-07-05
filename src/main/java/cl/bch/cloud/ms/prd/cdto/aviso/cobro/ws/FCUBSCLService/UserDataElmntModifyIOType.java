
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para UserDataElmnt-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="UserDataElmnt-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Prod-Ude" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="RTCHGRES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDECCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MINUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MAXUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUNDING_RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROUNDING_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SPREADTREATMENTEA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "UserDataElmnt-Modify-IO-Type", propOrder = {
    "prdcd",
    "prodUde"
})
public class UserDataElmntModifyIOType {

    @XmlElement(name = "PRDCD")
    protected String prdcd;
    @XmlElement(name = "Prod-Ude")
    protected List<UserDataElmntModifyIOType.ProdUde> prodUde;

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
     * Gets the value of the prodUde property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the prodUde property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getProdUde().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link UserDataElmntModifyIOType.ProdUde }
     * 
     * 
     * @return
     *     The value of the prodUde property.
     */
    public List<UserDataElmntModifyIOType.ProdUde> getProdUde() {
        if (prodUde == null) {
            prodUde = new ArrayList<>();
        }
        return this.prodUde;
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
     *         <element name="RTCHGRES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRDCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDEDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDETYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDECCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MINUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MAXUDEVAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="RATE_BASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUNDING_RULE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROUNDING_UNIT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SPREADTREATMENTEA" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "rtchgres",
        "prdcd",
        "udeid",
        "udedesc",
        "udetyp",
        "udeccy",
        "minudeval",
        "maxudeval",
        "ratebasis",
        "roundingrule",
        "roundingunit",
        "spreadtreatmentea"
    })
    public static class ProdUde {

        @XmlElement(name = "RTCHGRES")
        protected String rtchgres;
        @XmlElement(name = "PRDCD")
        protected String prdcd;
        @XmlElement(name = "UDEID")
        protected String udeid;
        @XmlElement(name = "UDEDESC")
        protected String udedesc;
        @XmlElement(name = "UDETYP")
        protected String udetyp;
        @XmlElement(name = "UDECCY")
        protected String udeccy;
        @XmlElement(name = "MINUDEVAL")
        protected BigDecimal minudeval;
        @XmlElement(name = "MAXUDEVAL")
        protected BigDecimal maxudeval;
        @XmlElement(name = "RATE_BASIS")
        protected String ratebasis;
        @XmlElement(name = "ROUNDING_RULE")
        protected String roundingrule;
        @XmlElement(name = "ROUNDING_UNIT")
        protected BigDecimal roundingunit;
        @XmlElement(name = "SPREADTREATMENTEA")
        protected String spreadtreatmentea;

        /**
         * Obtiene el valor de la propiedad rtchgres.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTCHGRES() {
            return rtchgres;
        }

        /**
         * Define el valor de la propiedad rtchgres.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTCHGRES(String value) {
            this.rtchgres = value;
        }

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
         * Obtiene el valor de la propiedad udedesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDEDESC() {
            return udedesc;
        }

        /**
         * Define el valor de la propiedad udedesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDEDESC(String value) {
            this.udedesc = value;
        }

        /**
         * Obtiene el valor de la propiedad udetyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDETYP() {
            return udetyp;
        }

        /**
         * Define el valor de la propiedad udetyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDETYP(String value) {
            this.udetyp = value;
        }

        /**
         * Obtiene el valor de la propiedad udeccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDECCY() {
            return udeccy;
        }

        /**
         * Define el valor de la propiedad udeccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDECCY(String value) {
            this.udeccy = value;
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
         * Obtiene el valor de la propiedad ratebasis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATEBASIS() {
            return ratebasis;
        }

        /**
         * Define el valor de la propiedad ratebasis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATEBASIS(String value) {
            this.ratebasis = value;
        }

        /**
         * Obtiene el valor de la propiedad roundingrule.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROUNDINGRULE() {
            return roundingrule;
        }

        /**
         * Define el valor de la propiedad roundingrule.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROUNDINGRULE(String value) {
            this.roundingrule = value;
        }

        /**
         * Obtiene el valor de la propiedad roundingunit.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getROUNDINGUNIT() {
            return roundingunit;
        }

        /**
         * Define el valor de la propiedad roundingunit.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setROUNDINGUNIT(BigDecimal value) {
            this.roundingunit = value;
        }

        /**
         * Obtiene el valor de la propiedad spreadtreatmentea.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPREADTREATMENTEA() {
            return spreadtreatmentea;
        }

        /**
         * Define el valor de la propiedad spreadtreatmentea.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPREADTREATMENTEA(String value) {
            this.spreadtreatmentea = value;
        }

    }

}
