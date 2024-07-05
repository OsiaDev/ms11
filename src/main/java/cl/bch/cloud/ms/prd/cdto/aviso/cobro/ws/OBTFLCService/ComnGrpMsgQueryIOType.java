
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ComnGrpMsg-Query-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ComnGrpMsg-Query-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="REFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="Commsg-45d-Text1" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLD_TAG45DTEXT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Commsg-45d-Text2" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLD_TAG45DTEXT2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Commsg-45d-Text3" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLD_TAG45DTEXT3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ComnGrpMsg-Query-IO-Type", propOrder = {
    "refno",
    "commsg45DText1",
    "commsg45DText2",
    "commsg45DText3"
})
public class ComnGrpMsgQueryIOType {

    @XmlElement(name = "REFNO", required = true)
    protected String refno;
    @XmlElement(name = "Commsg-45d-Text1")
    protected ComnGrpMsgQueryIOType.Commsg45DText1 commsg45DText1;
    @XmlElement(name = "Commsg-45d-Text2")
    protected ComnGrpMsgQueryIOType.Commsg45DText2 commsg45DText2;
    @XmlElement(name = "Commsg-45d-Text3")
    protected ComnGrpMsgQueryIOType.Commsg45DText3 commsg45DText3;

    /**
     * Obtiene el valor de la propiedad refno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREFNO() {
        return refno;
    }

    /**
     * Define el valor de la propiedad refno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREFNO(String value) {
        this.refno = value;
    }

    /**
     * Obtiene el valor de la propiedad commsg45DText1.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgQueryIOType.Commsg45DText1 }
     *     
     */
    public ComnGrpMsgQueryIOType.Commsg45DText1 getCommsg45DText1() {
        return commsg45DText1;
    }

    /**
     * Define el valor de la propiedad commsg45DText1.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgQueryIOType.Commsg45DText1 }
     *     
     */
    public void setCommsg45DText1(ComnGrpMsgQueryIOType.Commsg45DText1 value) {
        this.commsg45DText1 = value;
    }

    /**
     * Obtiene el valor de la propiedad commsg45DText2.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgQueryIOType.Commsg45DText2 }
     *     
     */
    public ComnGrpMsgQueryIOType.Commsg45DText2 getCommsg45DText2() {
        return commsg45DText2;
    }

    /**
     * Define el valor de la propiedad commsg45DText2.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgQueryIOType.Commsg45DText2 }
     *     
     */
    public void setCommsg45DText2(ComnGrpMsgQueryIOType.Commsg45DText2 value) {
        this.commsg45DText2 = value;
    }

    /**
     * Obtiene el valor de la propiedad commsg45DText3.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgQueryIOType.Commsg45DText3 }
     *     
     */
    public ComnGrpMsgQueryIOType.Commsg45DText3 getCommsg45DText3() {
        return commsg45DText3;
    }

    /**
     * Define el valor de la propiedad commsg45DText3.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgQueryIOType.Commsg45DText3 }
     *     
     */
    public void setCommsg45DText3(ComnGrpMsgQueryIOType.Commsg45DText3 value) {
        this.commsg45DText3 = value;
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
     *         <element name="FLD_TAG45DTEXT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldtag45DTEXT1"
    })
    public static class Commsg45DText1 {

        @XmlElement(name = "FLD_TAG45DTEXT1")
        protected String fldtag45DTEXT1;

        /**
         * Obtiene el valor de la propiedad fldtag45DTEXT1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG45DTEXT1() {
            return fldtag45DTEXT1;
        }

        /**
         * Define el valor de la propiedad fldtag45DTEXT1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG45DTEXT1(String value) {
            this.fldtag45DTEXT1 = value;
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
     *         <element name="FLD_TAG45DTEXT2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldtag45DTEXT2"
    })
    public static class Commsg45DText2 {

        @XmlElement(name = "FLD_TAG45DTEXT2")
        protected String fldtag45DTEXT2;

        /**
         * Obtiene el valor de la propiedad fldtag45DTEXT2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG45DTEXT2() {
            return fldtag45DTEXT2;
        }

        /**
         * Define el valor de la propiedad fldtag45DTEXT2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG45DTEXT2(String value) {
            this.fldtag45DTEXT2 = value;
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
     *         <element name="FLD_TAG45DTEXT3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldtag45DTEXT3"
    })
    public static class Commsg45DText3 {

        @XmlElement(name = "FLD_TAG45DTEXT3")
        protected String fldtag45DTEXT3;

        /**
         * Obtiene el valor de la propiedad fldtag45DTEXT3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDTAG45DTEXT3() {
            return fldtag45DTEXT3;
        }

        /**
         * Define el valor de la propiedad fldtag45DTEXT3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDTAG45DTEXT3(String value) {
            this.fldtag45DTEXT3 = value;
        }

    }

}
