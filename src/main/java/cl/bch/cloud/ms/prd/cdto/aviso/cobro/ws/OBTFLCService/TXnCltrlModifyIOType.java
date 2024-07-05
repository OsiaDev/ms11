
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TXnCltrl-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TXnCltrl-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Collateral" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *                   <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COLLTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COLLTPCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COLLTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="COLLTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADJSTSIGN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ADJSTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
@XmlType(name = "TXnCltrl-Modify-IO-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "collateral"
})
public class TXnCltrlModifyIOType {

    @XmlElement(name = "CONREFNO")
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "Collateral")
    protected TXnCltrlModifyIOType.Collateral collateral;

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
     * Obtiene el valor de la propiedad collateral.
     * 
     * @return
     *     possible object is
     *     {@link TXnCltrlModifyIOType.Collateral }
     *     
     */
    public TXnCltrlModifyIOType.Collateral getCollateral() {
        return collateral;
    }

    /**
     * Define el valor de la propiedad collateral.
     * 
     * @param value
     *     allowed object is
     *     {@link TXnCltrlModifyIOType.Collateral }
     *     
     */
    public void setCollateral(TXnCltrlModifyIOType.Collateral value) {
        this.collateral = value;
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
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
     *         <element name="EVENTCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COLLTCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COLLTPCT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COLLTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="COLLTDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADJSTSIGN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ADJSTAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "esn",
        "eventcd",
        "colltccy",
        "colltpct",
        "colltamt",
        "exrate",
        "colltdesc",
        "adjstsign",
        "adjstamt"
    })
    public static class Collateral {

        @XmlElement(name = "ESN", required = true)
        protected BigDecimal esn;
        @XmlElement(name = "EVENTCD")
        protected String eventcd;
        @XmlElement(name = "COLLTCCY")
        protected String colltccy;
        @XmlElement(name = "COLLTPCT")
        protected BigDecimal colltpct;
        @XmlElement(name = "COLLTAMT")
        protected BigDecimal colltamt;
        @XmlElement(name = "EXRATE")
        protected BigDecimal exrate;
        @XmlElement(name = "COLLTDESC")
        protected String colltdesc;
        @XmlElement(name = "ADJSTSIGN")
        protected BigDecimal adjstsign;
        @XmlElement(name = "ADJSTAMT")
        protected BigDecimal adjstamt;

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
         * Obtiene el valor de la propiedad eventcd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getEVENTCD() {
            return eventcd;
        }

        /**
         * Define el valor de la propiedad eventcd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setEVENTCD(String value) {
            this.eventcd = value;
        }

        /**
         * Obtiene el valor de la propiedad colltccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOLLTCCY() {
            return colltccy;
        }

        /**
         * Define el valor de la propiedad colltccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOLLTCCY(String value) {
            this.colltccy = value;
        }

        /**
         * Obtiene el valor de la propiedad colltpct.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCOLLTPCT() {
            return colltpct;
        }

        /**
         * Define el valor de la propiedad colltpct.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCOLLTPCT(BigDecimal value) {
            this.colltpct = value;
        }

        /**
         * Obtiene el valor de la propiedad colltamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCOLLTAMT() {
            return colltamt;
        }

        /**
         * Define el valor de la propiedad colltamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCOLLTAMT(BigDecimal value) {
            this.colltamt = value;
        }

        /**
         * Obtiene el valor de la propiedad exrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXRATE() {
            return exrate;
        }

        /**
         * Define el valor de la propiedad exrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXRATE(BigDecimal value) {
            this.exrate = value;
        }

        /**
         * Obtiene el valor de la propiedad colltdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOLLTDESC() {
            return colltdesc;
        }

        /**
         * Define el valor de la propiedad colltdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOLLTDESC(String value) {
            this.colltdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad adjstsign.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getADJSTSIGN() {
            return adjstsign;
        }

        /**
         * Define el valor de la propiedad adjstsign.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setADJSTSIGN(BigDecimal value) {
            this.adjstsign = value;
        }

        /**
         * Obtiene el valor de la propiedad adjstamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getADJSTAMT() {
            return adjstamt;
        }

        /**
         * Define el valor de la propiedad adjstamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setADJSTAMT(BigDecimal value) {
            this.adjstamt = value;
        }

    }

}
