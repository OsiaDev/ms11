
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TFSplitDtls-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TFSplitDtls-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Split-Master" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="BASISAMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BASISAMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="Split-Detail" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="SPTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SPTAMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SPTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SPTACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SPTACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SPTEXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SPTPRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="SPTPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LOANACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="NEGORATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="NEGO_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ORGEXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="SPTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TFSplitDtls-Full-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "splitMaster"
})
public class TFSplitDtlsFullType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "Split-Master")
    protected List<TFSplitDtlsFullType.SplitMaster> splitMaster;

    /**
     * Obtiene el valor de la propiedad conrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFNO() {
        return conrefno;
    }

    /**
     * Define el valor de la propiedad conrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFNO(String value) {
        this.conrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad latevnseqno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATEVNSEQNO() {
        return latevnseqno;
    }

    /**
     * Define el valor de la propiedad latevnseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATEVNSEQNO(BigDecimal value) {
        this.latevnseqno = value;
    }

    /**
     * Gets the value of the splitMaster property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the splitMaster property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSplitMaster().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFSplitDtlsFullType.SplitMaster }
     * 
     * 
     * @return
     *     The value of the splitMaster property.
     */
    public List<TFSplitDtlsFullType.SplitMaster> getSplitMaster() {
        if (splitMaster == null) {
            splitMaster = new ArrayList<>();
        }
        return this.splitMaster;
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
     *         <element name="BASISAMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BASISAMTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BASISAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="Split-Detail" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="SPTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SPTAMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SPTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SPTACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SPTACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SPTEXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SPTPRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="SPTPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LOANACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="NEGORATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="NEGO_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ORGEXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="SPTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "basisamttag",
        "basisamtccy",
        "basisamt",
        "splitDetail"
    })
    public static class SplitMaster {

        @XmlElement(name = "BASISAMTTAG")
        protected String basisamttag;
        @XmlElement(name = "BASISAMTCCY")
        protected String basisamtccy;
        @XmlElement(name = "BASISAMT")
        protected BigDecimal basisamt;
        @XmlElement(name = "Split-Detail")
        protected List<TFSplitDtlsFullType.SplitMaster.SplitDetail> splitDetail;

        /**
         * Obtiene el valor de la propiedad basisamttag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASISAMTTAG() {
            return basisamttag;
        }

        /**
         * Define el valor de la propiedad basisamttag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASISAMTTAG(String value) {
            this.basisamttag = value;
        }

        /**
         * Obtiene el valor de la propiedad basisamtccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBASISAMTCCY() {
            return basisamtccy;
        }

        /**
         * Define el valor de la propiedad basisamtccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBASISAMTCCY(String value) {
            this.basisamtccy = value;
        }

        /**
         * Obtiene el valor de la propiedad basisamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getBASISAMT() {
            return basisamt;
        }

        /**
         * Define el valor de la propiedad basisamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setBASISAMT(BigDecimal value) {
            this.basisamt = value;
        }

        /**
         * Gets the value of the splitDetail property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the splitDetail property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getSplitDetail().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link TFSplitDtlsFullType.SplitMaster.SplitDetail }
         * 
         * 
         * @return
         *     The value of the splitDetail property.
         */
        public List<TFSplitDtlsFullType.SplitMaster.SplitDetail> getSplitDetail() {
            if (splitDetail == null) {
                splitDetail = new ArrayList<>();
            }
            return this.splitDetail;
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
         *         <element name="SPTSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SPTAMTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SPTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SPTACBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SPTACCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SPTEXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SPTPRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="SPTPERCENTAGE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LOANACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="NEGORATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="NEGO_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ORGEXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="SPTACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "sptseqno",
            "sptamttag",
            "sptamt",
            "sptacbrn",
            "sptacccy",
            "sptexchrt",
            "sptprtyid",
            "sptpercentage",
            "loanacc",
            "negorate",
            "negorefno",
            "orgexrate",
            "sptacno"
        })
        public static class SplitDetail {

            @XmlElement(name = "SPTSEQNO")
            protected BigDecimal sptseqno;
            @XmlElement(name = "SPTAMTTAG")
            protected String sptamttag;
            @XmlElement(name = "SPTAMT")
            protected BigDecimal sptamt;
            @XmlElement(name = "SPTACBRN")
            protected String sptacbrn;
            @XmlElement(name = "SPTACCCY")
            protected String sptacccy;
            @XmlElement(name = "SPTEXCHRT")
            protected BigDecimal sptexchrt;
            @XmlElement(name = "SPTPRTYID")
            protected String sptprtyid;
            @XmlElement(name = "SPTPERCENTAGE")
            protected BigDecimal sptpercentage;
            @XmlElement(name = "LOANACC")
            protected String loanacc;
            @XmlElement(name = "NEGORATE")
            protected BigDecimal negorate;
            @XmlElement(name = "NEGO_REF_NO")
            protected String negorefno;
            @XmlElement(name = "ORGEXRATE")
            protected BigDecimal orgexrate;
            @XmlElement(name = "SPTACNO")
            protected String sptacno;

            /**
             * Obtiene el valor de la propiedad sptseqno.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSPTSEQNO() {
                return sptseqno;
            }

            /**
             * Define el valor de la propiedad sptseqno.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSPTSEQNO(BigDecimal value) {
                this.sptseqno = value;
            }

            /**
             * Obtiene el valor de la propiedad sptamttag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSPTAMTTAG() {
                return sptamttag;
            }

            /**
             * Define el valor de la propiedad sptamttag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSPTAMTTAG(String value) {
                this.sptamttag = value;
            }

            /**
             * Obtiene el valor de la propiedad sptamt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSPTAMT() {
                return sptamt;
            }

            /**
             * Define el valor de la propiedad sptamt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSPTAMT(BigDecimal value) {
                this.sptamt = value;
            }

            /**
             * Obtiene el valor de la propiedad sptacbrn.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSPTACBRN() {
                return sptacbrn;
            }

            /**
             * Define el valor de la propiedad sptacbrn.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSPTACBRN(String value) {
                this.sptacbrn = value;
            }

            /**
             * Obtiene el valor de la propiedad sptacccy.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSPTACCCY() {
                return sptacccy;
            }

            /**
             * Define el valor de la propiedad sptacccy.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSPTACCCY(String value) {
                this.sptacccy = value;
            }

            /**
             * Obtiene el valor de la propiedad sptexchrt.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSPTEXCHRT() {
                return sptexchrt;
            }

            /**
             * Define el valor de la propiedad sptexchrt.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSPTEXCHRT(BigDecimal value) {
                this.sptexchrt = value;
            }

            /**
             * Obtiene el valor de la propiedad sptprtyid.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSPTPRTYID() {
                return sptprtyid;
            }

            /**
             * Define el valor de la propiedad sptprtyid.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSPTPRTYID(String value) {
                this.sptprtyid = value;
            }

            /**
             * Obtiene el valor de la propiedad sptpercentage.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getSPTPERCENTAGE() {
                return sptpercentage;
            }

            /**
             * Define el valor de la propiedad sptpercentage.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setSPTPERCENTAGE(BigDecimal value) {
                this.sptpercentage = value;
            }

            /**
             * Obtiene el valor de la propiedad loanacc.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLOANACC() {
                return loanacc;
            }

            /**
             * Define el valor de la propiedad loanacc.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLOANACC(String value) {
                this.loanacc = value;
            }

            /**
             * Obtiene el valor de la propiedad negorate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getNEGORATE() {
                return negorate;
            }

            /**
             * Define el valor de la propiedad negorate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setNEGORATE(BigDecimal value) {
                this.negorate = value;
            }

            /**
             * Obtiene el valor de la propiedad negorefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getNEGOREFNO() {
                return negorefno;
            }

            /**
             * Define el valor de la propiedad negorefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setNEGOREFNO(String value) {
                this.negorefno = value;
            }

            /**
             * Obtiene el valor de la propiedad orgexrate.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getORGEXRATE() {
                return orgexrate;
            }

            /**
             * Define el valor de la propiedad orgexrate.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setORGEXRATE(BigDecimal value) {
                this.orgexrate = value;
            }

            /**
             * Obtiene el valor de la propiedad sptacno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSPTACNO() {
                return sptacno;
            }

            /**
             * Define el valor de la propiedad sptacno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSPTACNO(String value) {
                this.sptacno = value;
            }

        }

    }

}
