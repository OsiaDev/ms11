
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para GuaranteeAmendConfirm-Confirm-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeAmendConfirm-Confirm-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="NO_OF_AMND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="ANCMSG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ANCMSG_FUNCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SNDR_RCVR_INFO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FILE_IDENT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Collateral-details" type="{http://fcubs.ofss.com/service/OBTFLCService}TXnCltrl-Confirm-IO-Type" minOccurs="0"/>
 *         <element name="Txn-Fld-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFUDF-Confirm-IO-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Confirm-IO-Type" minOccurs="0"/>
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Confirm-IO-Type" minOccurs="0"/>
 *         <element name="Commission" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnCommDtls-Confirm-IO-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Confirm-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Confirm-IO-Type" minOccurs="0"/>
 *         <element name="Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFDOC-Confirm-IO-Type" minOccurs="0"/>
 *         <element name="Linkages" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnLnkDtls-Confirm-IO-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Confirm-IO-Type" minOccurs="0"/>
 *         <element name="Event" type="{http://fcubs.ofss.com/service/OBTFLCService}EvntsDetails-Confirm-IO-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GuaranteeAmendConfirm-Confirm-IO-Type", propOrder = {
    "contrefno",
    "remarks",
    "noofamnd",
    "ancmsg",
    "ancmsgfunction",
    "sndrrcvrinfo",
    "fileident",
    "collateralDetails",
    "txnFldMaster",
    "remarksMain",
    "charges",
    "commission",
    "settlements",
    "taxes",
    "master",
    "linkages",
    "instruction",
    "event"
})
public class GuaranteeAmendConfirmConfirmIOType {

    @XmlElement(name = "CONTREFNO", required = true)
    protected String contrefno;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "NO_OF_AMND")
    protected BigDecimal noofamnd;
    @XmlElement(name = "ANCMSG")
    protected String ancmsg;
    @XmlElement(name = "ANCMSG_FUNCTION")
    protected String ancmsgfunction;
    @XmlElement(name = "SNDR_RCVR_INFO")
    protected String sndrrcvrinfo;
    @XmlElement(name = "FILE_IDENT")
    protected String fileident;
    @XmlElement(name = "Collateral-details")
    protected TXnCltrlConfirmIOType collateralDetails;
    @XmlElement(name = "Txn-Fld-Master")
    protected CSCTFUDFConfirmIOType txnFldMaster;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsConfirmIOType remarksMain;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsConfirmIOType charges;
    @XmlElement(name = "Commission")
    protected TxnCommDtlsConfirmIOType commission;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsConfirmIOType settlements;
    @XmlElement(name = "Taxes")
    protected TxnTaxConfirmIOType taxes;
    @XmlElement(name = "Master")
    protected CSCTFDOCConfirmIOType master;
    @XmlElement(name = "Linkages")
    protected TxnLnkDtlsConfirmIOType linkages;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsConfirmIOType instruction;
    @XmlElement(name = "Event")
    protected EvntsDetailsConfirmIOType event;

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
     * Obtiene el valor de la propiedad remarks.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getREMARKS() {
        return remarks;
    }

    /**
     * Define el valor de la propiedad remarks.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setREMARKS(String value) {
        this.remarks = value;
    }

    /**
     * Obtiene el valor de la propiedad noofamnd.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNOOFAMND() {
        return noofamnd;
    }

    /**
     * Define el valor de la propiedad noofamnd.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNOOFAMND(BigDecimal value) {
        this.noofamnd = value;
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
     * Obtiene el valor de la propiedad sndrrcvrinfo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSNDRRCVRINFO() {
        return sndrrcvrinfo;
    }

    /**
     * Define el valor de la propiedad sndrrcvrinfo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSNDRRCVRINFO(String value) {
        this.sndrrcvrinfo = value;
    }

    /**
     * Obtiene el valor de la propiedad fileident.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFILEIDENT() {
        return fileident;
    }

    /**
     * Define el valor de la propiedad fileident.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFILEIDENT(String value) {
        this.fileident = value;
    }

    /**
     * Obtiene el valor de la propiedad collateralDetails.
     * 
     * @return
     *     possible object is
     *     {@link TXnCltrlConfirmIOType }
     *     
     */
    public TXnCltrlConfirmIOType getCollateralDetails() {
        return collateralDetails;
    }

    /**
     * Define el valor de la propiedad collateralDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link TXnCltrlConfirmIOType }
     *     
     */
    public void setCollateralDetails(TXnCltrlConfirmIOType value) {
        this.collateralDetails = value;
    }

    /**
     * Obtiene el valor de la propiedad txnFldMaster.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFUDFConfirmIOType }
     *     
     */
    public CSCTFUDFConfirmIOType getTxnFldMaster() {
        return txnFldMaster;
    }

    /**
     * Define el valor de la propiedad txnFldMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFUDFConfirmIOType }
     *     
     */
    public void setTxnFldMaster(CSCTFUDFConfirmIOType value) {
        this.txnFldMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad remarksMain.
     * 
     * @return
     *     possible object is
     *     {@link RemarksDtlsConfirmIOType }
     *     
     */
    public RemarksDtlsConfirmIOType getRemarksMain() {
        return remarksMain;
    }

    /**
     * Define el valor de la propiedad remarksMain.
     * 
     * @param value
     *     allowed object is
     *     {@link RemarksDtlsConfirmIOType }
     *     
     */
    public void setRemarksMain(RemarksDtlsConfirmIOType value) {
        this.remarksMain = value;
    }

    /**
     * Obtiene el valor de la propiedad charges.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsConfirmIOType }
     *     
     */
    public TFTxnChgDtlsConfirmIOType getCharges() {
        return charges;
    }

    /**
     * Define el valor de la propiedad charges.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsConfirmIOType }
     *     
     */
    public void setCharges(TFTxnChgDtlsConfirmIOType value) {
        this.charges = value;
    }

    /**
     * Obtiene el valor de la propiedad commission.
     * 
     * @return
     *     possible object is
     *     {@link TxnCommDtlsConfirmIOType }
     *     
     */
    public TxnCommDtlsConfirmIOType getCommission() {
        return commission;
    }

    /**
     * Define el valor de la propiedad commission.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnCommDtlsConfirmIOType }
     *     
     */
    public void setCommission(TxnCommDtlsConfirmIOType value) {
        this.commission = value;
    }

    /**
     * Obtiene el valor de la propiedad settlements.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnSetlDtlsConfirmIOType }
     *     
     */
    public TFTxnSetlDtlsConfirmIOType getSettlements() {
        return settlements;
    }

    /**
     * Define el valor de la propiedad settlements.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnSetlDtlsConfirmIOType }
     *     
     */
    public void setSettlements(TFTxnSetlDtlsConfirmIOType value) {
        this.settlements = value;
    }

    /**
     * Obtiene el valor de la propiedad taxes.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxConfirmIOType }
     *     
     */
    public TxnTaxConfirmIOType getTaxes() {
        return taxes;
    }

    /**
     * Define el valor de la propiedad taxes.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxConfirmIOType }
     *     
     */
    public void setTaxes(TxnTaxConfirmIOType value) {
        this.taxes = value;
    }

    /**
     * Obtiene el valor de la propiedad master.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFDOCConfirmIOType }
     *     
     */
    public CSCTFDOCConfirmIOType getMaster() {
        return master;
    }

    /**
     * Define el valor de la propiedad master.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFDOCConfirmIOType }
     *     
     */
    public void setMaster(CSCTFDOCConfirmIOType value) {
        this.master = value;
    }

    /**
     * Obtiene el valor de la propiedad linkages.
     * 
     * @return
     *     possible object is
     *     {@link TxnLnkDtlsConfirmIOType }
     *     
     */
    public TxnLnkDtlsConfirmIOType getLinkages() {
        return linkages;
    }

    /**
     * Define el valor de la propiedad linkages.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnLnkDtlsConfirmIOType }
     *     
     */
    public void setLinkages(TxnLnkDtlsConfirmIOType value) {
        this.linkages = value;
    }

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsConfirmIOType }
     *     
     */
    public TFContInsDtlsConfirmIOType getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsConfirmIOType }
     *     
     */
    public void setInstruction(TFContInsDtlsConfirmIOType value) {
        this.instruction = value;
    }

    /**
     * Obtiene el valor de la propiedad event.
     * 
     * @return
     *     possible object is
     *     {@link EvntsDetailsConfirmIOType }
     *     
     */
    public EvntsDetailsConfirmIOType getEvent() {
        return event;
    }

    /**
     * Define el valor de la propiedad event.
     * 
     * @param value
     *     allowed object is
     *     {@link EvntsDetailsConfirmIOType }
     *     
     */
    public void setEvent(EvntsDetailsConfirmIOType value) {
        this.event = value;
    }

}
