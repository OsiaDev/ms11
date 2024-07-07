
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ProdMisDetails-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ProdMisDetails-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="MISGRP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="POOLCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CSTCD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CSTCD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CSTCD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CSTCD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Default-Mis-Codes" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="MISCLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MISCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ProdMisDetails-Full-Type", propOrder = {
    "misgrp",
    "poolcd",
    "cstcd1",
    "cstcd2",
    "cstcd4",
    "cstcd5",
    "defaultMisCodes"
})
public class ProdMisDetailsFullType {

    @XmlElement(name = "MISGRP")
    protected String misgrp;
    @XmlElement(name = "POOLCD")
    protected String poolcd;
    @XmlElement(name = "CSTCD1")
    protected String cstcd1;
    @XmlElement(name = "CSTCD2")
    protected String cstcd2;
    @XmlElement(name = "CSTCD4")
    protected String cstcd4;
    @XmlElement(name = "CSTCD5")
    protected String cstcd5;
    @XmlElement(name = "Default-Mis-Codes")
    protected List<ProdMisDetailsFullType.DefaultMisCodes> defaultMisCodes;

    /**
     * Obtiene el valor de la propiedad misgrp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMISGRP() {
        return misgrp;
    }

    /**
     * Define el valor de la propiedad misgrp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMISGRP(String value) {
        this.misgrp = value;
    }

    /**
     * Obtiene el valor de la propiedad poolcd.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPOOLCD() {
        return poolcd;
    }

    /**
     * Define el valor de la propiedad poolcd.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPOOLCD(String value) {
        this.poolcd = value;
    }

    /**
     * Obtiene el valor de la propiedad cstcd1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCSTCD1() {
        return cstcd1;
    }

    /**
     * Define el valor de la propiedad cstcd1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCSTCD1(String value) {
        this.cstcd1 = value;
    }

    /**
     * Obtiene el valor de la propiedad cstcd2.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCSTCD2() {
        return cstcd2;
    }

    /**
     * Define el valor de la propiedad cstcd2.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCSTCD2(String value) {
        this.cstcd2 = value;
    }

    /**
     * Obtiene el valor de la propiedad cstcd4.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCSTCD4() {
        return cstcd4;
    }

    /**
     * Define el valor de la propiedad cstcd4.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCSTCD4(String value) {
        this.cstcd4 = value;
    }

    /**
     * Obtiene el valor de la propiedad cstcd5.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCSTCD5() {
        return cstcd5;
    }

    /**
     * Define el valor de la propiedad cstcd5.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCSTCD5(String value) {
        this.cstcd5 = value;
    }

    /**
     * Gets the value of the defaultMisCodes property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the defaultMisCodes property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDefaultMisCodes().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ProdMisDetailsFullType.DefaultMisCodes }
     * 
     * 
     * @return
     *     The value of the defaultMisCodes property.
     */
    public List<ProdMisDetailsFullType.DefaultMisCodes> getDefaultMisCodes() {
        if (defaultMisCodes == null) {
            defaultMisCodes = new ArrayList<>();
        }
        return this.defaultMisCodes;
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
     *         <element name="MISCLS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MISCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "miscls",
        "miscd"
    })
    public static class DefaultMisCodes {

        @XmlElement(name = "MISCLS")
        protected String miscls;
        @XmlElement(name = "MISCD")
        protected String miscd;

        /**
         * Obtiene el valor de la propiedad miscls.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISCLS() {
            return miscls;
        }

        /**
         * Define el valor de la propiedad miscls.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISCLS(String value) {
            this.miscls = value;
        }

        /**
         * Obtiene el valor de la propiedad miscd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMISCD() {
            return miscd;
        }

        /**
         * Define el valor de la propiedad miscd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMISCD(String value) {
            this.miscd = value;
        }

    }

}
