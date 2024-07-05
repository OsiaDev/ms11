
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para GuaranteeClaimSim-Close-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeClaimSim-Close-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CLAIM_SEQNO" type="{http://www.w3.org/2001/XMLSchema}decimal"/>
 *         <element name="REMRKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TEMPLATEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Ffts" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Close-IO-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Close-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Close-IO-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Close-IO-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Close-IO-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GuaranteeClaimSim-Close-IO-Type", propOrder = {
    "conrefno",
    "claimseqno",
    "remrks",
    "templateid",
    "ancmsg",
    "ancmsgfunction",
    "ffts",
    "settlements",
    "charges",
    "taxes",
    "remarksMain",
    "instruction"
})
public class GuaranteeClaimSimCloseIOType {

    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "CLAIM_SEQNO", required = true)
    protected BigDecimal claimseqno;
    @XmlElement(name = "REMRKS")
    protected String remrks;
    @XmlElement(name = "TEMPLATEID")
    protected String templateid;
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "Ffts", required = true)
    protected List<GuaranteeClaimSimCloseIOType.Ffts> ffts;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsCloseIOType settlements;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsCloseIOType charges;
    @XmlElement(name = "Taxes")
    protected TxnTaxCloseIOType taxes;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsCloseIOType remarksMain;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsCloseIOType instruction;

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
     * Obtiene el valor de la propiedad claimseqno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCLAIMSEQNO() {
        return claimseqno;
    }

    /**
     * Define el valor de la propiedad claimseqno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCLAIMSEQNO(BigDecimal value) {
        this.claimseqno = value;
    }

    /**
     * Obtiene el valor de la propiedad remrks.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREMRKS() {
        return remrks;
    }

    /**
     * Define el valor de la propiedad remrks.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREMRKS(String value) {
        this.remrks = value;
    }

    /**
     * Obtiene el valor de la propiedad templateid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTEMPLATEID() {
        return templateid;
    }

    /**
     * Define el valor de la propiedad templateid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTEMPLATEID(String value) {
        this.templateid = value;
    }

    /**
     * Obtiene el valor de la propiedad ancmsg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getANCMSG() {
        return ancmsg;
    }

    /**
     * Define el valor de la propiedad ancmsg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setANCMSG(String value) {
        this.ancmsg = value;
    }

    /**
     * Obtiene el valor de la propiedad ancmsgfunction.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getANCMSGFUNCTION() {
        return ancmsgfunction;
    }

    /**
     * Define el valor de la propiedad ancmsgfunction.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setANCMSGFUNCTION(String value) {
        this.ancmsgfunction = value;
    }

    /**
     * Gets the value of the ffts property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the ffts property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFfts().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeClaimSimCloseIOType.Ffts }
     * 
     * 
     * @return
     *     The value of the ffts property.
     */
    public List<GuaranteeClaimSimCloseIOType.Ffts> getFfts() {
        if (ffts == null) {
            ffts = new ArrayList<>();
        }
        return this.ffts;
    }

    /**
     * Obtiene el valor de la propiedad settlements.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnSetlDtlsCloseIOType }
     *     
     */
    public TFTxnSetlDtlsCloseIOType getSettlements() {
        return settlements;
    }

    /**
     * Define el valor de la propiedad settlements.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnSetlDtlsCloseIOType }
     *     
     */
    public void setSettlements(TFTxnSetlDtlsCloseIOType value) {
        this.settlements = value;
    }

    /**
     * Obtiene el valor de la propiedad charges.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsCloseIOType }
     *     
     */
    public TFTxnChgDtlsCloseIOType getCharges() {
        return charges;
    }

    /**
     * Define el valor de la propiedad charges.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsCloseIOType }
     *     
     */
    public void setCharges(TFTxnChgDtlsCloseIOType value) {
        this.charges = value;
    }

    /**
     * Obtiene el valor de la propiedad taxes.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxCloseIOType }
     *     
     */
    public TxnTaxCloseIOType getTaxes() {
        return taxes;
    }

    /**
     * Define el valor de la propiedad taxes.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxCloseIOType }
     *     
     */
    public void setTaxes(TxnTaxCloseIOType value) {
        this.taxes = value;
    }

    /**
     * Obtiene el valor de la propiedad remarksMain.
     * 
     * @return
     *     possible object is
     *     {@link RemarksDtlsCloseIOType }
     *     
     */
    public RemarksDtlsCloseIOType getRemarksMain() {
        return remarksMain;
    }

    /**
     * Define el valor de la propiedad remarksMain.
     * 
     * @param value
     *     allowed object is
     *     {@link RemarksDtlsCloseIOType }
     *     
     */
    public void setRemarksMain(RemarksDtlsCloseIOType value) {
        this.remarksMain = value;
    }

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsCloseIOType }
     *     
     */
    public TFContInsDtlsCloseIOType getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsCloseIOType }
     *     
     */
    public void setInstruction(TFContInsDtlsCloseIOType value) {
        this.instruction = value;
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
     *         <element name="CONREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FFTINSCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FFTINSDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MSGTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "conrefno",
        "verno",
        "esn",
        "fftinscd",
        "fftinsdesc",
        "msgtype"
    })
    public static class Ffts {

        @XmlElement(name = "CONREFNO")
        protected String conrefno;
        @XmlElement(name = "VERNO")
        protected BigDecimal verno;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "FFTINSCD")
        protected String fftinscd;
        @XmlElement(name = "FFTINSDESC")
        protected String fftinsdesc;
        @XmlElement(name = "MSGTYPE")
        protected String msgtype;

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
         * Obtiene el valor de la propiedad verno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getVERNO() {
            return verno;
        }

        /**
         * Define el valor de la propiedad verno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setVERNO(BigDecimal value) {
            this.verno = value;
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
         * Obtiene el valor de la propiedad fftinscd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFFTINSCD() {
            return fftinscd;
        }

        /**
         * Define el valor de la propiedad fftinscd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFFTINSCD(String value) {
            this.fftinscd = value;
        }

        /**
         * Obtiene el valor de la propiedad fftinsdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFFTINSDESC() {
            return fftinsdesc;
        }

        /**
         * Define el valor de la propiedad fftinsdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFFTINSDESC(String value) {
            this.fftinsdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad msgtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMSGTYPE() {
            return msgtype;
        }

        /**
         * Define el valor de la propiedad msgtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMSGTYPE(String value) {
            this.msgtype = value;
        }

    }

}
