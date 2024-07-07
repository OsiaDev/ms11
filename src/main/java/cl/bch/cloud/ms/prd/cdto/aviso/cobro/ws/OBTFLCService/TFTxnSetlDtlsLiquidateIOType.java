
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TFTxnSetlDtls-Liquidate-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TFTxnSetlDtls-Liquidate-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="LATEVNSEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Contract-Settlement" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="IBANACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTSPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SPREADDEFN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TAGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ERICCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ERIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="GENMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Settlement-Detail" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="INSTRCD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INSTRCD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INSTRCD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INSTRCD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ITIMEIND1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ITIMEIND2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ITIMEIND3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INSTRCD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BANKOPERCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="INSTRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="TRNSTYPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REGREP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="REGREP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENVCONT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENVCONT2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENVCONT3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENVCONT4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="ENVCONT5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Lcl_Clearing" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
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
@XmlType(name = "TFTxnSetlDtls-Liquidate-IO-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "contractSettlement"
})
public class TFTxnSetlDtlsLiquidateIOType {

    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "Contract-Settlement", required = true)
    protected List<TFTxnSetlDtlsLiquidateIOType.ContractSettlement> contractSettlement;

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
     * Gets the value of the contractSettlement property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the contractSettlement property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getContractSettlement().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFTxnSetlDtlsLiquidateIOType.ContractSettlement }
     * 
     * 
     * @return
     *     The value of the contractSettlement property.
     */
    public List<TFTxnSetlDtlsLiquidateIOType.ContractSettlement> getContractSettlement() {
        if (contractSettlement == null) {
            contractSettlement = new ArrayList<>();
        }
        return this.contractSettlement;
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
     *         <element name="IBANACNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTSPREAD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SPREADDEFN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TAGCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCCCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EXRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NETIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ERICCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ERIAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="GENMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RATECD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Settlement-Detail" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="INSTRCD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INSTRCD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INSTRCD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INSTRCD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ITIMEIND1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ITIMEIND2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ITIMEIND3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INSTRCD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BANKOPERCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="INSTRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="TRNSTYPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REGREP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="REGREP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENVCONT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENVCONT2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENVCONT3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENVCONT4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="ENVCONT5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Lcl_Clearing" minOccurs="0">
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
    @XmlType(name = "", propOrder = {
        "ibanacno",
        "custspread",
        "spreaddefn",
        "compnt",
        "tagccy",
        "accbrn",
        "accccy",
        "exrate",
        "netind",
        "ericcy",
        "eriamt",
        "genmsg",
        "ratecd",
        "acc",
        "settlementDetail",
        "lclClearing"
    })
    public static class ContractSettlement {

        @XmlElement(name = "IBANACNO")
        protected String ibanacno;
        @XmlElement(name = "CUSTSPREAD")
        protected BigDecimal custspread;
        @XmlElement(name = "SPREADDEFN")
        protected String spreaddefn;
        @XmlElement(name = "COMPNT")
        protected String compnt;
        @XmlElement(name = "TAGCCY")
        protected String tagccy;
        @XmlElement(name = "ACCBRN")
        protected String accbrn;
        @XmlElement(name = "ACCCCY")
        protected String accccy;
        @XmlElement(name = "EXRATE")
        protected BigDecimal exrate;
        @XmlElement(name = "NETIND")
        protected String netind;
        @XmlElement(name = "ERICCY")
        protected String ericcy;
        @XmlElement(name = "ERIAMT")
        protected BigDecimal eriamt;
        @XmlElement(name = "GENMSG")
        protected String genmsg;
        @XmlElement(name = "RATECD")
        protected String ratecd;
        @XmlElement(name = "ACC")
        protected String acc;
        @XmlElement(name = "Settlement-Detail")
        protected List<TFTxnSetlDtlsLiquidateIOType.ContractSettlement.SettlementDetail> settlementDetail;
        @XmlElement(name = "Lcl_Clearing")
        protected TFTxnSetlDtlsLiquidateIOType.ContractSettlement.LclClearing lclClearing;

        /**
         * Obtiene el valor de la propiedad ibanacno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getIBANACNO() {
            return ibanacno;
        }

        /**
         * Define el valor de la propiedad ibanacno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setIBANACNO(String value) {
            this.ibanacno = value;
        }

        /**
         * Obtiene el valor de la propiedad custspread.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getCUSTSPREAD() {
            return custspread;
        }

        /**
         * Define el valor de la propiedad custspread.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setCUSTSPREAD(BigDecimal value) {
            this.custspread = value;
        }

        /**
         * Obtiene el valor de la propiedad spreaddefn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSPREADDEFN() {
            return spreaddefn;
        }

        /**
         * Define el valor de la propiedad spreaddefn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSPREADDEFN(String value) {
            this.spreaddefn = value;
        }

        /**
         * Obtiene el valor de la propiedad compnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOMPNT() {
            return compnt;
        }

        /**
         * Define el valor de la propiedad compnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOMPNT(String value) {
            this.compnt = value;
        }

        /**
         * Obtiene el valor de la propiedad tagccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTAGCCY() {
            return tagccy;
        }

        /**
         * Define el valor de la propiedad tagccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTAGCCY(String value) {
            this.tagccy = value;
        }

        /**
         * Obtiene el valor de la propiedad accbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCBRN() {
            return accbrn;
        }

        /**
         * Define el valor de la propiedad accbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCBRN(String value) {
            this.accbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad accccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCCCY() {
            return accccy;
        }

        /**
         * Define el valor de la propiedad accccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCCCY(String value) {
            this.accccy = value;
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
         * Obtiene el valor de la propiedad netind.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNETIND() {
            return netind;
        }

        /**
         * Define el valor de la propiedad netind.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNETIND(String value) {
            this.netind = value;
        }

        /**
         * Obtiene el valor de la propiedad ericcy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getERICCY() {
            return ericcy;
        }

        /**
         * Define el valor de la propiedad ericcy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setERICCY(String value) {
            this.ericcy = value;
        }

        /**
         * Obtiene el valor de la propiedad eriamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getERIAMT() {
            return eriamt;
        }

        /**
         * Define el valor de la propiedad eriamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setERIAMT(BigDecimal value) {
            this.eriamt = value;
        }

        /**
         * Obtiene el valor de la propiedad genmsg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGENMSG() {
            return genmsg;
        }

        /**
         * Define el valor de la propiedad genmsg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGENMSG(String value) {
            this.genmsg = value;
        }

        /**
         * Obtiene el valor de la propiedad ratecd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRATECD() {
            return ratecd;
        }

        /**
         * Define el valor de la propiedad ratecd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRATECD(String value) {
            this.ratecd = value;
        }

        /**
         * Obtiene el valor de la propiedad acc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACC() {
            return acc;
        }

        /**
         * Define el valor de la propiedad acc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACC(String value) {
            this.acc = value;
        }

        /**
         * Gets the value of the settlementDetail property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the settlementDetail property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getSettlementDetail().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link TFTxnSetlDtlsLiquidateIOType.ContractSettlement.SettlementDetail }
         * 
         * 
         * @return
         *     The value of the settlementDetail property.
         */
        public List<TFTxnSetlDtlsLiquidateIOType.ContractSettlement.SettlementDetail> getSettlementDetail() {
            if (settlementDetail == null) {
                settlementDetail = new ArrayList<>();
            }
            return this.settlementDetail;
        }

        /**
         * Obtiene el valor de la propiedad lclClearing.
         * 
         * @return
         *     possible object is
         *     {@link TFTxnSetlDtlsLiquidateIOType.ContractSettlement.LclClearing }
         *     
         */
        public TFTxnSetlDtlsLiquidateIOType.ContractSettlement.LclClearing getLclClearing() {
            return lclClearing;
        }

        /**
         * Define el valor de la propiedad lclClearing.
         * 
         * @param value
         *     allowed object is
         *     {@link TFTxnSetlDtlsLiquidateIOType.ContractSettlement.LclClearing }
         *     
         */
        public void setLclClearing(TFTxnSetlDtlsLiquidateIOType.ContractSettlement.LclClearing value) {
            this.lclClearing = value;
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
        public static class LclClearing {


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
         *         <element name="INSTRCD1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INSTRCD2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INSTRCD3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INSTRCD4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ITIMEIND1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ITIMEIND2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ITIMEIND3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INSTRCD5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="COMPNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BANKOPERCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="INSTRCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="TRNSTYPCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REGREP1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REGREP2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="REGREP3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENVCONT1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENVCONT2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENVCONT3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENVCONT4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="ENVCONT5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "instrcd1",
            "instrcd2",
            "instrcd3",
            "instrcd4",
            "itimeind1",
            "itimeind2",
            "itimeind3",
            "instrcd5",
            "contrefno",
            "esn",
            "compnt",
            "bankopercd",
            "instrcd",
            "trnstypcd",
            "regrep1",
            "regrep2",
            "regrep3",
            "envcont1",
            "envcont2",
            "envcont3",
            "envcont4",
            "envcont5"
        })
        public static class SettlementDetail {

            @XmlElement(name = "INSTRCD1")
            protected String instrcd1;
            @XmlElement(name = "INSTRCD2")
            protected String instrcd2;
            @XmlElement(name = "INSTRCD3")
            protected String instrcd3;
            @XmlElement(name = "INSTRCD4")
            protected String instrcd4;
            @XmlElement(name = "ITIMEIND1")
            protected String itimeind1;
            @XmlElement(name = "ITIMEIND2")
            protected String itimeind2;
            @XmlElement(name = "ITIMEIND3")
            protected String itimeind3;
            @XmlElement(name = "INSTRCD5")
            protected String instrcd5;
            @XmlElement(name = "CONTREFNO")
            protected String contrefno;
            @XmlElement(name = "ESN")
            protected BigDecimal esn;
            @XmlElement(name = "COMPNT")
            protected String compnt;
            @XmlElement(name = "BANKOPERCD")
            protected String bankopercd;
            @XmlElement(name = "INSTRCD")
            protected String instrcd;
            @XmlElement(name = "TRNSTYPCD")
            protected String trnstypcd;
            @XmlElement(name = "REGREP1")
            protected String regrep1;
            @XmlElement(name = "REGREP2")
            protected String regrep2;
            @XmlElement(name = "REGREP3")
            protected String regrep3;
            @XmlElement(name = "ENVCONT1")
            protected String envcont1;
            @XmlElement(name = "ENVCONT2")
            protected String envcont2;
            @XmlElement(name = "ENVCONT3")
            protected String envcont3;
            @XmlElement(name = "ENVCONT4")
            protected String envcont4;
            @XmlElement(name = "ENVCONT5")
            protected String envcont5;

            /**
             * Obtiene el valor de la propiedad instrcd1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTRCD1() {
                return instrcd1;
            }

            /**
             * Define el valor de la propiedad instrcd1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTRCD1(String value) {
                this.instrcd1 = value;
            }

            /**
             * Obtiene el valor de la propiedad instrcd2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTRCD2() {
                return instrcd2;
            }

            /**
             * Define el valor de la propiedad instrcd2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTRCD2(String value) {
                this.instrcd2 = value;
            }

            /**
             * Obtiene el valor de la propiedad instrcd3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTRCD3() {
                return instrcd3;
            }

            /**
             * Define el valor de la propiedad instrcd3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTRCD3(String value) {
                this.instrcd3 = value;
            }

            /**
             * Obtiene el valor de la propiedad instrcd4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTRCD4() {
                return instrcd4;
            }

            /**
             * Define el valor de la propiedad instrcd4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTRCD4(String value) {
                this.instrcd4 = value;
            }

            /**
             * Obtiene el valor de la propiedad itimeind1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getITIMEIND1() {
                return itimeind1;
            }

            /**
             * Define el valor de la propiedad itimeind1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setITIMEIND1(String value) {
                this.itimeind1 = value;
            }

            /**
             * Obtiene el valor de la propiedad itimeind2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getITIMEIND2() {
                return itimeind2;
            }

            /**
             * Define el valor de la propiedad itimeind2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setITIMEIND2(String value) {
                this.itimeind2 = value;
            }

            /**
             * Obtiene el valor de la propiedad itimeind3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getITIMEIND3() {
                return itimeind3;
            }

            /**
             * Define el valor de la propiedad itimeind3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setITIMEIND3(String value) {
                this.itimeind3 = value;
            }

            /**
             * Obtiene el valor de la propiedad instrcd5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTRCD5() {
                return instrcd5;
            }

            /**
             * Define el valor de la propiedad instrcd5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTRCD5(String value) {
                this.instrcd5 = value;
            }

            /**
             * Obtiene el valor de la propiedad contrefno.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCONTREFNO() {
                return contrefno;
            }

            /**
             * Define el valor de la propiedad contrefno.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCONTREFNO(String value) {
                this.contrefno = value;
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
             * Obtiene el valor de la propiedad compnt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPNT() {
                return compnt;
            }

            /**
             * Define el valor de la propiedad compnt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPNT(String value) {
                this.compnt = value;
            }

            /**
             * Obtiene el valor de la propiedad bankopercd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBANKOPERCD() {
                return bankopercd;
            }

            /**
             * Define el valor de la propiedad bankopercd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBANKOPERCD(String value) {
                this.bankopercd = value;
            }

            /**
             * Obtiene el valor de la propiedad instrcd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getINSTRCD() {
                return instrcd;
            }

            /**
             * Define el valor de la propiedad instrcd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setINSTRCD(String value) {
                this.instrcd = value;
            }

            /**
             * Obtiene el valor de la propiedad trnstypcd.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getTRNSTYPCD() {
                return trnstypcd;
            }

            /**
             * Define el valor de la propiedad trnstypcd.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setTRNSTYPCD(String value) {
                this.trnstypcd = value;
            }

            /**
             * Obtiene el valor de la propiedad regrep1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREGREP1() {
                return regrep1;
            }

            /**
             * Define el valor de la propiedad regrep1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREGREP1(String value) {
                this.regrep1 = value;
            }

            /**
             * Obtiene el valor de la propiedad regrep2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREGREP2() {
                return regrep2;
            }

            /**
             * Define el valor de la propiedad regrep2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREGREP2(String value) {
                this.regrep2 = value;
            }

            /**
             * Obtiene el valor de la propiedad regrep3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getREGREP3() {
                return regrep3;
            }

            /**
             * Define el valor de la propiedad regrep3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setREGREP3(String value) {
                this.regrep3 = value;
            }

            /**
             * Obtiene el valor de la propiedad envcont1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getENVCONT1() {
                return envcont1;
            }

            /**
             * Define el valor de la propiedad envcont1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setENVCONT1(String value) {
                this.envcont1 = value;
            }

            /**
             * Obtiene el valor de la propiedad envcont2.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getENVCONT2() {
                return envcont2;
            }

            /**
             * Define el valor de la propiedad envcont2.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setENVCONT2(String value) {
                this.envcont2 = value;
            }

            /**
             * Obtiene el valor de la propiedad envcont3.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getENVCONT3() {
                return envcont3;
            }

            /**
             * Define el valor de la propiedad envcont3.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setENVCONT3(String value) {
                this.envcont3 = value;
            }

            /**
             * Obtiene el valor de la propiedad envcont4.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getENVCONT4() {
                return envcont4;
            }

            /**
             * Define el valor de la propiedad envcont4.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setENVCONT4(String value) {
                this.envcont4 = value;
            }

            /**
             * Obtiene el valor de la propiedad envcont5.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getENVCONT5() {
                return envcont5;
            }

            /**
             * Define el valor de la propiedad envcont5.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setENVCONT5(String value) {
                this.envcont5 = value;
            }

        }

    }

}
