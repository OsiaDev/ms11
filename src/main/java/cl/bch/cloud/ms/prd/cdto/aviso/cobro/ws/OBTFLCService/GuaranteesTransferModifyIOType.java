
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
 * <p>Clase Java para GuaranteesTransfer-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteesTransfer-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FRMREF" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TRANSAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TRANSDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="NEWEXPDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TOGUUSERREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SUBSYSSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CONREFGOOD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SLNOGOOD" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="CONREFSHIP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SLNOSHIP" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="TXNSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Parties-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PARTYTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ADDRS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CNTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Document-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="SLNODOC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DOCTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="NOCOPIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NOORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Transfer-Limits" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="PARTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIMITAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LINKAGEPERC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="LINKEDREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIABILITY_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Advices" maxOccurs="unbounded">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="PRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHG_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="Ffts" maxOccurs="unbounded">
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
 *         <element name="Charges" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnChgDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Settlements" type="{http://fcubs.ofss.com/service/OBTFLCService}TFTxnSetlDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Txn-Fld-Master" type="{http://fcubs.ofss.com/service/OBTFLCService}CSCTFUDF-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Taxes" type="{http://fcubs.ofss.com/service/OBTFLCService}TxnTax-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Remarks-Main" type="{http://fcubs.ofss.com/service/OBTFLCService}RemarksDtls-Modify-IO-Type" minOccurs="0"/>
 *         <element name="ComnmsgMaster" type="{http://fcubs.ofss.com/service/OBTFLCService}ComnGrpMsg-Modify-IO-Type" minOccurs="0"/>
 *         <element name="Instruction" type="{http://fcubs.ofss.com/service/OBTFLCService}TFContInsDtls-Modify-IO-Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GuaranteesTransfer-Modify-IO-Type", propOrder = {
    "frmref",
    "esn",
    "transamt",
    "transdt",
    "newexpdt",
    "toguuserref",
    "subsysstat",
    "conrefgood",
    "slnogood",
    "conrefship",
    "slnoship",
    "txnstat",
    "authstat",
    "remarks",
    "partiesDetails",
    "documentDetails",
    "transferLimits",
    "advices",
    "charges",
    "settlements",
    "txnFldMaster",
    "taxes",
    "remarksMain",
    "comnmsgMaster",
    "instruction"
})
public class GuaranteesTransferModifyIOType {

    @XmlElement(name = "FRMREF", required = true)
    protected String frmref;
    @XmlElement(name = "ESN")
    protected BigDecimal esn;
    @XmlElement(name = "TRANSAMT")
    protected BigDecimal transamt;
    @XmlElement(name = "TRANSDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar transdt;
    @XmlElement(name = "NEWEXPDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar newexpdt;
    @XmlElement(name = "TOGUUSERREF")
    protected String toguuserref;
    @XmlElement(name = "SUBSYSSTAT")
    protected String subsysstat;
    @XmlElement(name = "CONREFGOOD")
    protected String conrefgood;
    @XmlElement(name = "SLNOGOOD")
    protected BigDecimal slnogood;
    @XmlElement(name = "CONREFSHIP")
    protected String conrefship;
    @XmlElement(name = "SLNOSHIP")
    protected BigDecimal slnoship;
    @XmlElement(name = "TXNSTAT")
    protected String txnstat;
    @XmlElement(name = "AUTHSTAT")
    protected String authstat;
    @XmlElement(name = "REMARKS")
    protected String remarks;
    @XmlElement(name = "Parties-Details")
    protected List<GuaranteesTransferModifyIOType.PartiesDetails> partiesDetails;
    @XmlElement(name = "Document-Details")
    protected List<GuaranteesTransferModifyIOType.DocumentDetails> documentDetails;
    @XmlElement(name = "Transfer-Limits")
    protected List<GuaranteesTransferModifyIOType.TransferLimits> transferLimits;
    @XmlElement(name = "Advices", required = true)
    protected List<GuaranteesTransferModifyIOType.Advices> advices;
    @XmlElement(name = "Charges")
    protected TFTxnChgDtlsModifyIOType charges;
    @XmlElement(name = "Settlements")
    protected TFTxnSetlDtlsModifyIOType settlements;
    @XmlElement(name = "Txn-Fld-Master")
    protected CSCTFUDFModifyIOType txnFldMaster;
    @XmlElement(name = "Taxes")
    protected TxnTaxModifyIOType taxes;
    @XmlElement(name = "Remarks-Main")
    protected RemarksDtlsModifyIOType remarksMain;
    @XmlElement(name = "ComnmsgMaster")
    protected ComnGrpMsgModifyIOType comnmsgMaster;
    @XmlElement(name = "Instruction")
    protected TFContInsDtlsModifyIOType instruction;

    /**
     * Obtiene el valor de la propiedad frmref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFRMREF() {
        return frmref;
    }

    /**
     * Define el valor de la propiedad frmref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFRMREF(String value) {
        this.frmref = value;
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
     * Obtiene el valor de la propiedad transamt.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTRANSAMT() {
        return transamt;
    }

    /**
     * Define el valor de la propiedad transamt.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTRANSAMT(BigDecimal value) {
        this.transamt = value;
    }

    /**
     * Obtiene el valor de la propiedad transdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTRANSDT() {
        return transdt;
    }

    /**
     * Define el valor de la propiedad transdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTRANSDT(XMLGregorianCalendar value) {
        this.transdt = value;
    }

    /**
     * Obtiene el valor de la propiedad newexpdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getNEWEXPDT() {
        return newexpdt;
    }

    /**
     * Define el valor de la propiedad newexpdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setNEWEXPDT(XMLGregorianCalendar value) {
        this.newexpdt = value;
    }

    /**
     * Obtiene el valor de la propiedad toguuserref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTOGUUSERREF() {
        return toguuserref;
    }

    /**
     * Define el valor de la propiedad toguuserref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTOGUUSERREF(String value) {
        this.toguuserref = value;
    }

    /**
     * Obtiene el valor de la propiedad subsysstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSUBSYSSTAT() {
        return subsysstat;
    }

    /**
     * Define el valor de la propiedad subsysstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSUBSYSSTAT(String value) {
        this.subsysstat = value;
    }

    /**
     * Obtiene el valor de la propiedad conrefgood.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFGOOD() {
        return conrefgood;
    }

    /**
     * Define el valor de la propiedad conrefgood.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFGOOD(String value) {
        this.conrefgood = value;
    }

    /**
     * Obtiene el valor de la propiedad slnogood.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSLNOGOOD() {
        return slnogood;
    }

    /**
     * Define el valor de la propiedad slnogood.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSLNOGOOD(BigDecimal value) {
        this.slnogood = value;
    }

    /**
     * Obtiene el valor de la propiedad conrefship.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONREFSHIP() {
        return conrefship;
    }

    /**
     * Define el valor de la propiedad conrefship.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONREFSHIP(String value) {
        this.conrefship = value;
    }

    /**
     * Obtiene el valor de la propiedad slnoship.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getSLNOSHIP() {
        return slnoship;
    }

    /**
     * Define el valor de la propiedad slnoship.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setSLNOSHIP(BigDecimal value) {
        this.slnoship = value;
    }

    /**
     * Obtiene el valor de la propiedad txnstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNSTAT() {
        return txnstat;
    }

    /**
     * Define el valor de la propiedad txnstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNSTAT(String value) {
        this.txnstat = value;
    }

    /**
     * Obtiene el valor de la propiedad authstat.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAUTHSTAT() {
        return authstat;
    }

    /**
     * Define el valor de la propiedad authstat.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAUTHSTAT(String value) {
        this.authstat = value;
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
     * Gets the value of the partiesDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the partiesDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPartiesDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteesTransferModifyIOType.PartiesDetails }
     * 
     * 
     * @return
     *     The value of the partiesDetails property.
     */
    public List<GuaranteesTransferModifyIOType.PartiesDetails> getPartiesDetails() {
        if (partiesDetails == null) {
            partiesDetails = new ArrayList<>();
        }
        return this.partiesDetails;
    }

    /**
     * Gets the value of the documentDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the documentDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDocumentDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteesTransferModifyIOType.DocumentDetails }
     * 
     * 
     * @return
     *     The value of the documentDetails property.
     */
    public List<GuaranteesTransferModifyIOType.DocumentDetails> getDocumentDetails() {
        if (documentDetails == null) {
            documentDetails = new ArrayList<>();
        }
        return this.documentDetails;
    }

    /**
     * Gets the value of the transferLimits property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the transferLimits property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTransferLimits().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteesTransferModifyIOType.TransferLimits }
     * 
     * 
     * @return
     *     The value of the transferLimits property.
     */
    public List<GuaranteesTransferModifyIOType.TransferLimits> getTransferLimits() {
        if (transferLimits == null) {
            transferLimits = new ArrayList<>();
        }
        return this.transferLimits;
    }

    /**
     * Gets the value of the advices property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the advices property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdvices().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteesTransferModifyIOType.Advices }
     * 
     * 
     * @return
     *     The value of the advices property.
     */
    public List<GuaranteesTransferModifyIOType.Advices> getAdvices() {
        if (advices == null) {
            advices = new ArrayList<>();
        }
        return this.advices;
    }

    /**
     * Obtiene el valor de la propiedad charges.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnChgDtlsModifyIOType }
     *     
     */
    public TFTxnChgDtlsModifyIOType getCharges() {
        return charges;
    }

    /**
     * Define el valor de la propiedad charges.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnChgDtlsModifyIOType }
     *     
     */
    public void setCharges(TFTxnChgDtlsModifyIOType value) {
        this.charges = value;
    }

    /**
     * Obtiene el valor de la propiedad settlements.
     * 
     * @return
     *     possible object is
     *     {@link TFTxnSetlDtlsModifyIOType }
     *     
     */
    public TFTxnSetlDtlsModifyIOType getSettlements() {
        return settlements;
    }

    /**
     * Define el valor de la propiedad settlements.
     * 
     * @param value
     *     allowed object is
     *     {@link TFTxnSetlDtlsModifyIOType }
     *     
     */
    public void setSettlements(TFTxnSetlDtlsModifyIOType value) {
        this.settlements = value;
    }

    /**
     * Obtiene el valor de la propiedad txnFldMaster.
     * 
     * @return
     *     possible object is
     *     {@link CSCTFUDFModifyIOType }
     *     
     */
    public CSCTFUDFModifyIOType getTxnFldMaster() {
        return txnFldMaster;
    }

    /**
     * Define el valor de la propiedad txnFldMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link CSCTFUDFModifyIOType }
     *     
     */
    public void setTxnFldMaster(CSCTFUDFModifyIOType value) {
        this.txnFldMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad taxes.
     * 
     * @return
     *     possible object is
     *     {@link TxnTaxModifyIOType }
     *     
     */
    public TxnTaxModifyIOType getTaxes() {
        return taxes;
    }

    /**
     * Define el valor de la propiedad taxes.
     * 
     * @param value
     *     allowed object is
     *     {@link TxnTaxModifyIOType }
     *     
     */
    public void setTaxes(TxnTaxModifyIOType value) {
        this.taxes = value;
    }

    /**
     * Obtiene el valor de la propiedad remarksMain.
     * 
     * @return
     *     possible object is
     *     {@link RemarksDtlsModifyIOType }
     *     
     */
    public RemarksDtlsModifyIOType getRemarksMain() {
        return remarksMain;
    }

    /**
     * Define el valor de la propiedad remarksMain.
     * 
     * @param value
     *     allowed object is
     *     {@link RemarksDtlsModifyIOType }
     *     
     */
    public void setRemarksMain(RemarksDtlsModifyIOType value) {
        this.remarksMain = value;
    }

    /**
     * Obtiene el valor de la propiedad comnmsgMaster.
     * 
     * @return
     *     possible object is
     *     {@link ComnGrpMsgModifyIOType }
     *     
     */
    public ComnGrpMsgModifyIOType getComnmsgMaster() {
        return comnmsgMaster;
    }

    /**
     * Define el valor de la propiedad comnmsgMaster.
     * 
     * @param value
     *     allowed object is
     *     {@link ComnGrpMsgModifyIOType }
     *     
     */
    public void setComnmsgMaster(ComnGrpMsgModifyIOType value) {
        this.comnmsgMaster = value;
    }

    /**
     * Obtiene el valor de la propiedad instruction.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsModifyIOType }
     *     
     */
    public TFContInsDtlsModifyIOType getInstruction() {
        return instruction;
    }

    /**
     * Define el valor de la propiedad instruction.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsModifyIOType }
     *     
     */
    public void setInstruction(TFContInsDtlsModifyIOType value) {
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
     *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="EVENT_SEQ_NO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MSG_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SUPRESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRIORITY" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="PRTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MEDIUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHG_REQD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="Ffts" maxOccurs="unbounded">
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
        "contractrefno",
        "eventseqno",
        "msgtype",
        "supress",
        "priority",
        "prty",
        "medium",
        "prtyid",
        "prtyname",
        "chgreqd",
        "ffts"
    })
    public static class Advices {

        @XmlElement(name = "CONTRACT_REF_NO")
        protected String contractrefno;
        @XmlElement(name = "EVENT_SEQ_NO")
        protected BigDecimal eventseqno;
        @XmlElement(name = "MSG_TYPE")
        protected String msgtype;
        @XmlElement(name = "SUPRESS")
        protected String supress;
        @XmlElement(name = "PRIORITY")
        protected BigDecimal priority;
        @XmlElement(name = "PRTY")
        protected String prty;
        @XmlElement(name = "MEDIUM")
        protected String medium;
        @XmlElement(name = "PRTYID")
        protected String prtyid;
        @XmlElement(name = "PRTYNAME")
        protected String prtyname;
        @XmlElement(name = "CHG_REQD")
        protected String chgreqd;
        @XmlElement(name = "Ffts", required = true)
        protected List<GuaranteesTransferModifyIOType.Advices.Ffts> ffts;

        /**
         * Obtiene el valor de la propiedad contractrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCONTRACTREFNO() {
            return contractrefno;
        }

        /**
         * Define el valor de la propiedad contractrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCONTRACTREFNO(String value) {
            this.contractrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad eventseqno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEVENTSEQNO() {
            return eventseqno;
        }

        /**
         * Define el valor de la propiedad eventseqno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEVENTSEQNO(BigDecimal value) {
            this.eventseqno = value;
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

        /**
         * Obtiene el valor de la propiedad supress.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSUPRESS() {
            return supress;
        }

        /**
         * Define el valor de la propiedad supress.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSUPRESS(String value) {
            this.supress = value;
        }

        /**
         * Obtiene el valor de la propiedad priority.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getPRIORITY() {
            return priority;
        }

        /**
         * Define el valor de la propiedad priority.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setPRIORITY(BigDecimal value) {
            this.priority = value;
        }

        /**
         * Obtiene el valor de la propiedad prty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTY() {
            return prty;
        }

        /**
         * Define el valor de la propiedad prty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTY(String value) {
            this.prty = value;
        }

        /**
         * Obtiene el valor de la propiedad medium.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMEDIUM() {
            return medium;
        }

        /**
         * Define el valor de la propiedad medium.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMEDIUM(String value) {
            this.medium = value;
        }

        /**
         * Obtiene el valor de la propiedad prtyid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYID() {
            return prtyid;
        }

        /**
         * Define el valor de la propiedad prtyid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYID(String value) {
            this.prtyid = value;
        }

        /**
         * Obtiene el valor de la propiedad prtyname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRTYNAME() {
            return prtyname;
        }

        /**
         * Define el valor de la propiedad prtyname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRTYNAME(String value) {
            this.prtyname = value;
        }

        /**
         * Obtiene el valor de la propiedad chgreqd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGREQD() {
            return chgreqd;
        }

        /**
         * Define el valor de la propiedad chgreqd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGREQD(String value) {
            this.chgreqd = value;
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
         * {@link GuaranteesTransferModifyIOType.Advices.Ffts }
         * 
         * 
         * @return
         *     The value of the ffts property.
         */
        public List<GuaranteesTransferModifyIOType.Advices.Ffts> getFfts() {
            if (ffts == null) {
                ffts = new ArrayList<>();
            }
            return this.ffts;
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
        public static class Ffts {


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
     *         <element name="SLNODOC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="DOCCD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DOCTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="NOCOPIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NOORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "slnodoc",
        "doccd",
        "doctp",
        "nocopies",
        "nooriginal"
    })
    public static class DocumentDetails {

        @XmlElement(name = "SLNODOC")
        protected BigDecimal slnodoc;
        @XmlElement(name = "DOCCD")
        protected String doccd;
        @XmlElement(name = "DOCTP")
        protected String doctp;
        @XmlElement(name = "NOCOPIES")
        protected BigDecimal nocopies;
        @XmlElement(name = "NOORIGINAL")
        protected String nooriginal;

        /**
         * Obtiene el valor de la propiedad slnodoc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSLNODOC() {
            return slnodoc;
        }

        /**
         * Define el valor de la propiedad slnodoc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSLNODOC(BigDecimal value) {
            this.slnodoc = value;
        }

        /**
         * Obtiene el valor de la propiedad doccd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCCD() {
            return doccd;
        }

        /**
         * Define el valor de la propiedad doccd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCCD(String value) {
            this.doccd = value;
        }

        /**
         * Obtiene el valor de la propiedad doctp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCTP() {
            return doctp;
        }

        /**
         * Define el valor de la propiedad doctp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCTP(String value) {
            this.doctp = value;
        }

        /**
         * Obtiene el valor de la propiedad nocopies.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNOCOPIES() {
            return nocopies;
        }

        /**
         * Define el valor de la propiedad nocopies.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNOCOPIES(BigDecimal value) {
            this.nocopies = value;
        }

        /**
         * Obtiene el valor de la propiedad nooriginal.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNOORIGINAL() {
            return nooriginal;
        }

        /**
         * Define el valor de la propiedad nooriginal.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNOORIGINAL(String value) {
            this.nooriginal = value;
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
     *         <element name="PARTYTP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTYID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTYNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ADDRS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CNTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "partytp",
        "partyid",
        "partyname",
        "addrs1",
        "addrs2",
        "addrs3",
        "addrs4",
        "cnty"
    })
    public static class PartiesDetails {

        @XmlElement(name = "PARTYTP")
        protected String partytp;
        @XmlElement(name = "PARTYID")
        protected String partyid;
        @XmlElement(name = "PARTYNAME")
        protected String partyname;
        @XmlElement(name = "ADDRS1")
        protected String addrs1;
        @XmlElement(name = "ADDRS2")
        protected String addrs2;
        @XmlElement(name = "ADDRS3")
        protected String addrs3;
        @XmlElement(name = "ADDRS4")
        protected String addrs4;
        @XmlElement(name = "CNTY")
        protected String cnty;

        /**
         * Obtiene el valor de la propiedad partytp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYTP() {
            return partytp;
        }

        /**
         * Define el valor de la propiedad partytp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYTP(String value) {
            this.partytp = value;
        }

        /**
         * Obtiene el valor de la propiedad partyid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYID() {
            return partyid;
        }

        /**
         * Define el valor de la propiedad partyid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYID(String value) {
            this.partyid = value;
        }

        /**
         * Obtiene el valor de la propiedad partyname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYNAME() {
            return partyname;
        }

        /**
         * Define el valor de la propiedad partyname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYNAME(String value) {
            this.partyname = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS1() {
            return addrs1;
        }

        /**
         * Define el valor de la propiedad addrs1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS1(String value) {
            this.addrs1 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS2() {
            return addrs2;
        }

        /**
         * Define el valor de la propiedad addrs2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS2(String value) {
            this.addrs2 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS3() {
            return addrs3;
        }

        /**
         * Define el valor de la propiedad addrs3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS3(String value) {
            this.addrs3 = value;
        }

        /**
         * Obtiene el valor de la propiedad addrs4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getADDRS4() {
            return addrs4;
        }

        /**
         * Define el valor de la propiedad addrs4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setADDRS4(String value) {
            this.addrs4 = value;
        }

        /**
         * Obtiene el valor de la propiedad cnty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCNTY() {
            return cnty;
        }

        /**
         * Define el valor de la propiedad cnty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCNTY(String value) {
            this.cnty = value;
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
     *         <element name="PARTYTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIMITAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="AMOUNTTAG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGE_TYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LINKAGEPERC" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="LINKEDREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIABILITY_NUMBER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SLNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
        "partytyp",
        "limitamt",
        "amounttag",
        "custno",
        "linkagetype",
        "linkageperc",
        "linkedrefno",
        "liabilitynumber",
        "slno"
    })
    public static class TransferLimits {

        @XmlElement(name = "PARTYTYP")
        protected String partytyp;
        @XmlElement(name = "LIMITAMT")
        protected BigDecimal limitamt;
        @XmlElement(name = "AMOUNTTAG")
        protected String amounttag;
        @XmlElement(name = "CUSTNO")
        protected String custno;
        @XmlElement(name = "LINKAGE_TYPE")
        protected String linkagetype;
        @XmlElement(name = "LINKAGEPERC")
        protected BigDecimal linkageperc;
        @XmlElement(name = "LINKEDREFNO")
        protected String linkedrefno;
        @XmlElement(name = "LIABILITY_NUMBER")
        protected String liabilitynumber;
        @XmlElement(name = "SLNO")
        protected BigDecimal slno;

        /**
         * Obtiene el valor de la propiedad partytyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTYTYP() {
            return partytyp;
        }

        /**
         * Define el valor de la propiedad partytyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTYTYP(String value) {
            this.partytyp = value;
        }

        /**
         * Obtiene el valor de la propiedad limitamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLIMITAMT() {
            return limitamt;
        }

        /**
         * Define el valor de la propiedad limitamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLIMITAMT(BigDecimal value) {
            this.limitamt = value;
        }

        /**
         * Obtiene el valor de la propiedad amounttag.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMOUNTTAG() {
            return amounttag;
        }

        /**
         * Define el valor de la propiedad amounttag.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMOUNTTAG(String value) {
            this.amounttag = value;
        }

        /**
         * Obtiene el valor de la propiedad custno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTNO() {
            return custno;
        }

        /**
         * Define el valor de la propiedad custno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTNO(String value) {
            this.custno = value;
        }

        /**
         * Obtiene el valor de la propiedad linkagetype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKAGETYPE() {
            return linkagetype;
        }

        /**
         * Define el valor de la propiedad linkagetype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKAGETYPE(String value) {
            this.linkagetype = value;
        }

        /**
         * Obtiene el valor de la propiedad linkageperc.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getLINKAGEPERC() {
            return linkageperc;
        }

        /**
         * Define el valor de la propiedad linkageperc.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setLINKAGEPERC(BigDecimal value) {
            this.linkageperc = value;
        }

        /**
         * Obtiene el valor de la propiedad linkedrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLINKEDREFNO() {
            return linkedrefno;
        }

        /**
         * Define el valor de la propiedad linkedrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLINKEDREFNO(String value) {
            this.linkedrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad liabilitynumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIABILITYNUMBER() {
            return liabilitynumber;
        }

        /**
         * Define el valor de la propiedad liabilitynumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIABILITYNUMBER(String value) {
            this.liabilitynumber = value;
        }

        /**
         * Obtiene el valor de la propiedad slno.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSLNO() {
            return slno;
        }

        /**
         * Define el valor de la propiedad slno.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSLNO(BigDecimal value) {
            this.slno = value;
        }

    }

}
