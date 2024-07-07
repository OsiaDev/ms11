
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TFTxnSetlDtls-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TFTxnSetlDtls-Modify-IO-Type">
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
 *                   <element name="BANKPRIOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RTGSNW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRANSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INSNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHGDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMNTDET1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMNTDET2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMNTDET3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYMNTDET4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDTRRCVINFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDTRRCVINFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDTRRCVINFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDTRRCVINFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDTRRCVINFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RECVCVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REIMINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REIMINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REIMINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REIMINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCWITHINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCWITHINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCWITHINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCWITHINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDCUST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDCUST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDCUST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDCUST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBEN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBEN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBEN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBEN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRACPREFIX" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRPRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRPRYBIC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRPRYACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRPRYNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AGID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="POSACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COUNTRFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDRTORECV6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCWITHINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REIMINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCORRS15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDCUST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBEN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOTIATEDRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NEGOREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDINST6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORDCUST6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BENINST6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ULTBEN6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="REIMINST6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="INTERMEDIARY6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RCVRCORRS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACCWITHINST6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYABLEBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="WAIVEINSTCHARGES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PAYABLEBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SNDR_TO_RCVR_INFO6_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "TFTxnSetlDtls-Modify-IO-Type", propOrder = {
    "conrefno",
    "latevnseqno",
    "contractSettlement"
})
public class TFTxnSetlDtlsModifyIOType {

    @XmlElement(name = "CONREFNO", required = true)
    protected String conrefno;
    @XmlElement(name = "LATEVNSEQNO")
    protected BigDecimal latevnseqno;
    @XmlElement(name = "Contract-Settlement", required = true)
    protected List<TFTxnSetlDtlsModifyIOType.ContractSettlement> contractSettlement;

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
     * {@link TFTxnSetlDtlsModifyIOType.ContractSettlement }
     * 
     * 
     * @return
     *     The value of the contractSettlement property.
     */
    public List<TFTxnSetlDtlsModifyIOType.ContractSettlement> getContractSettlement() {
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
     *         <element name="BANKPRIOR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RTGSNW" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYBY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRANSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSTYP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INSNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHGDET" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMNTDET1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMNTDET2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMNTDET3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYMNTDET4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDTRRCVINFO1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDTRRCVINFO2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDTRRCVINFO3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDTRRCVINFO4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDTRRCVINFO5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RECVCVR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RECEIVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REIMINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REIMINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REIMINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REIMINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRS1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRS2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRS3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRS4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCWITHINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCWITHINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCWITHINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCWITHINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDCUST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDCUST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDCUST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDCUST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENINST1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENINST2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENINST3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENINST4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBEN1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBEN2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBEN3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBEN4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRACPREFIX" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRPRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRSTID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRPRYBIC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRPRYACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRPRYNAM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AGID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="POSACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COUNTRFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDRTORECV6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCWITHINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REIMINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCORRS15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDCUST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDINST5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBEN5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRCRIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC_DESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORGEXCHRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOTIATEDRATE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NEGOREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDINST6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORDCUST6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BENINST6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ULTBEN6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="REIMINST6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="INTERMEDIARY6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RCVRCORRS6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACCWITHINST6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYABLEBANK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="WAIVEINSTCHARGES" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PAYABLEBRANCH" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO1_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO2_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO3_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO4_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO5_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SNDR_TO_RCVR_INFO6_FOR_COVER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "bankprior",
        "rtgsnw",
        "payby",
        "transtyp",
        "instyp",
        "insno",
        "chgdet",
        "paymntdet1",
        "paymntdet2",
        "paymntdet3",
        "paymntdet4",
        "sndtrrcvinfo1",
        "sndtrrcvinfo2",
        "sndtrrcvinfo3",
        "sndtrrcvinfo4",
        "sndtrrcvinfo5",
        "recvcvr",
        "receiver",
        "reiminst1",
        "reiminst2",
        "reiminst3",
        "reiminst4",
        "rcvrcorrs1",
        "rcvrcorrs2",
        "rcvrcorrs3",
        "rcvrcorrs4",
        "intermediary1",
        "intermediary2",
        "intermediary3",
        "intermediary4",
        "accwithinst1",
        "accwithinst2",
        "accwithinst3",
        "accwithinst4",
        "ordinst1",
        "ordinst2",
        "ordinst3",
        "ordinst4",
        "ordcust1",
        "ordcust2",
        "ordcust3",
        "ordcust4",
        "beninst1",
        "beninst2",
        "beninst3",
        "beninst4",
        "ultben1",
        "ultben2",
        "ultben3",
        "ultben4",
        "countracprefix",
        "countrprdcat",
        "countrstid",
        "source",
        "countrprybic",
        "countrpryacc",
        "countrprynam",
        "agid",
        "posacc",
        "countrflg",
        "sndrtorecv6",
        "accwithinst5",
        "beninst5",
        "intermediary5",
        "reiminst5",
        "rcorrs15",
        "ordcust5",
        "ordinst5",
        "ultben5",
        "drcrind",
        "accdesc",
        "orgexchrate",
        "negotiatedrate",
        "negorefno",
        "ordinst6",
        "ordcust6",
        "beninst6",
        "ultben6",
        "reiminst6",
        "intermediary6",
        "rcvrcorrs6",
        "accwithinst6",
        "payablebank",
        "waiveinstcharges",
        "payablebranch",
        "acc",
        "sndrtorcvrinfo1FORCOVER",
        "sndrtorcvrinfo2FORCOVER",
        "sndrtorcvrinfo3FORCOVER",
        "sndrtorcvrinfo4FORCOVER",
        "sndrtorcvrinfo5FORCOVER",
        "sndrtorcvrinfo6FORCOVER",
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
        @XmlElement(name = "BANKPRIOR")
        protected String bankprior;
        @XmlElement(name = "RTGSNW")
        protected String rtgsnw;
        @XmlElement(name = "PAYBY")
        protected String payby;
        @XmlElement(name = "TRANSTYP")
        protected String transtyp;
        @XmlElement(name = "INSTYP")
        protected String instyp;
        @XmlElement(name = "INSNO")
        protected String insno;
        @XmlElement(name = "CHGDET")
        protected String chgdet;
        @XmlElement(name = "PAYMNTDET1")
        protected String paymntdet1;
        @XmlElement(name = "PAYMNTDET2")
        protected String paymntdet2;
        @XmlElement(name = "PAYMNTDET3")
        protected String paymntdet3;
        @XmlElement(name = "PAYMNTDET4")
        protected String paymntdet4;
        @XmlElement(name = "SNDTRRCVINFO1")
        protected String sndtrrcvinfo1;
        @XmlElement(name = "SNDTRRCVINFO2")
        protected String sndtrrcvinfo2;
        @XmlElement(name = "SNDTRRCVINFO3")
        protected String sndtrrcvinfo3;
        @XmlElement(name = "SNDTRRCVINFO4")
        protected String sndtrrcvinfo4;
        @XmlElement(name = "SNDTRRCVINFO5")
        protected String sndtrrcvinfo5;
        @XmlElement(name = "RECVCVR")
        protected String recvcvr;
        @XmlElement(name = "RECEIVER")
        protected String receiver;
        @XmlElement(name = "REIMINST1")
        protected String reiminst1;
        @XmlElement(name = "REIMINST2")
        protected String reiminst2;
        @XmlElement(name = "REIMINST3")
        protected String reiminst3;
        @XmlElement(name = "REIMINST4")
        protected String reiminst4;
        @XmlElement(name = "RCVRCORRS1")
        protected String rcvrcorrs1;
        @XmlElement(name = "RCVRCORRS2")
        protected String rcvrcorrs2;
        @XmlElement(name = "RCVRCORRS3")
        protected String rcvrcorrs3;
        @XmlElement(name = "RCVRCORRS4")
        protected String rcvrcorrs4;
        @XmlElement(name = "INTERMEDIARY1")
        protected String intermediary1;
        @XmlElement(name = "INTERMEDIARY2")
        protected String intermediary2;
        @XmlElement(name = "INTERMEDIARY3")
        protected String intermediary3;
        @XmlElement(name = "INTERMEDIARY4")
        protected String intermediary4;
        @XmlElement(name = "ACCWITHINST1")
        protected String accwithinst1;
        @XmlElement(name = "ACCWITHINST2")
        protected String accwithinst2;
        @XmlElement(name = "ACCWITHINST3")
        protected String accwithinst3;
        @XmlElement(name = "ACCWITHINST4")
        protected String accwithinst4;
        @XmlElement(name = "ORDINST1")
        protected String ordinst1;
        @XmlElement(name = "ORDINST2")
        protected String ordinst2;
        @XmlElement(name = "ORDINST3")
        protected String ordinst3;
        @XmlElement(name = "ORDINST4")
        protected String ordinst4;
        @XmlElement(name = "ORDCUST1")
        protected String ordcust1;
        @XmlElement(name = "ORDCUST2")
        protected String ordcust2;
        @XmlElement(name = "ORDCUST3")
        protected String ordcust3;
        @XmlElement(name = "ORDCUST4")
        protected String ordcust4;
        @XmlElement(name = "BENINST1")
        protected String beninst1;
        @XmlElement(name = "BENINST2")
        protected String beninst2;
        @XmlElement(name = "BENINST3")
        protected String beninst3;
        @XmlElement(name = "BENINST4")
        protected String beninst4;
        @XmlElement(name = "ULTBEN1")
        protected String ultben1;
        @XmlElement(name = "ULTBEN2")
        protected String ultben2;
        @XmlElement(name = "ULTBEN3")
        protected String ultben3;
        @XmlElement(name = "ULTBEN4")
        protected String ultben4;
        @XmlElement(name = "COUNTRACPREFIX")
        protected String countracprefix;
        @XmlElement(name = "COUNTRPRDCAT")
        protected String countrprdcat;
        @XmlElement(name = "COUNTRSTID")
        protected String countrstid;
        @XmlElement(name = "SOURCE")
        protected String source;
        @XmlElement(name = "COUNTRPRYBIC")
        protected String countrprybic;
        @XmlElement(name = "COUNTRPRYACC")
        protected String countrpryacc;
        @XmlElement(name = "COUNTRPRYNAM")
        protected String countrprynam;
        @XmlElement(name = "AGID")
        protected String agid;
        @XmlElement(name = "POSACC")
        protected String posacc;
        @XmlElement(name = "COUNTRFLG")
        protected String countrflg;
        @XmlElement(name = "SNDRTORECV6")
        protected String sndrtorecv6;
        @XmlElement(name = "ACCWITHINST5")
        protected String accwithinst5;
        @XmlElement(name = "BENINST5")
        protected String beninst5;
        @XmlElement(name = "INTERMEDIARY5")
        protected String intermediary5;
        @XmlElement(name = "REIMINST5")
        protected String reiminst5;
        @XmlElement(name = "RCORRS15")
        protected String rcorrs15;
        @XmlElement(name = "ORDCUST5")
        protected String ordcust5;
        @XmlElement(name = "ORDINST5")
        protected String ordinst5;
        @XmlElement(name = "ULTBEN5")
        protected String ultben5;
        @XmlElement(name = "DRCRIND")
        protected String drcrind;
        @XmlElement(name = "ACC_DESC")
        protected String accdesc;
        @XmlElement(name = "ORGEXCHRATE")
        protected BigDecimal orgexchrate;
        @XmlElement(name = "NEGOTIATEDRATE")
        protected BigDecimal negotiatedrate;
        @XmlElement(name = "NEGOREFNO")
        protected String negorefno;
        @XmlElement(name = "ORDINST6")
        protected String ordinst6;
        @XmlElement(name = "ORDCUST6")
        protected String ordcust6;
        @XmlElement(name = "BENINST6")
        protected String beninst6;
        @XmlElement(name = "ULTBEN6")
        protected String ultben6;
        @XmlElement(name = "REIMINST6")
        protected String reiminst6;
        @XmlElement(name = "INTERMEDIARY6")
        protected String intermediary6;
        @XmlElement(name = "RCVRCORRS6")
        protected String rcvrcorrs6;
        @XmlElement(name = "ACCWITHINST6")
        protected String accwithinst6;
        @XmlElement(name = "PAYABLEBANK")
        protected String payablebank;
        @XmlElement(name = "WAIVEINSTCHARGES")
        protected String waiveinstcharges;
        @XmlElement(name = "PAYABLEBRANCH")
        protected String payablebranch;
        @XmlElement(name = "ACC")
        protected String acc;
        @XmlElement(name = "SNDR_TO_RCVR_INFO1_FOR_COVER")
        protected String sndrtorcvrinfo1FORCOVER;
        @XmlElement(name = "SNDR_TO_RCVR_INFO2_FOR_COVER")
        protected String sndrtorcvrinfo2FORCOVER;
        @XmlElement(name = "SNDR_TO_RCVR_INFO3_FOR_COVER")
        protected String sndrtorcvrinfo3FORCOVER;
        @XmlElement(name = "SNDR_TO_RCVR_INFO4_FOR_COVER")
        protected String sndrtorcvrinfo4FORCOVER;
        @XmlElement(name = "SNDR_TO_RCVR_INFO5_FOR_COVER")
        protected String sndrtorcvrinfo5FORCOVER;
        @XmlElement(name = "SNDR_TO_RCVR_INFO6_FOR_COVER")
        protected String sndrtorcvrinfo6FORCOVER;
        @XmlElement(name = "Settlement-Detail")
        protected List<TFTxnSetlDtlsModifyIOType.ContractSettlement.SettlementDetail> settlementDetail;
        @XmlElement(name = "Lcl_Clearing")
        protected TFTxnSetlDtlsModifyIOType.ContractSettlement.LclClearing lclClearing;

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
         * Obtiene el valor de la propiedad bankprior.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBANKPRIOR() {
            return bankprior;
        }

        /**
         * Define el valor de la propiedad bankprior.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBANKPRIOR(String value) {
            this.bankprior = value;
        }

        /**
         * Obtiene el valor de la propiedad rtgsnw.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRTGSNW() {
            return rtgsnw;
        }

        /**
         * Define el valor de la propiedad rtgsnw.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRTGSNW(String value) {
            this.rtgsnw = value;
        }

        /**
         * Obtiene el valor de la propiedad payby.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYBY() {
            return payby;
        }

        /**
         * Define el valor de la propiedad payby.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYBY(String value) {
            this.payby = value;
        }

        /**
         * Obtiene el valor de la propiedad transtyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRANSTYP() {
            return transtyp;
        }

        /**
         * Define el valor de la propiedad transtyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRANSTYP(String value) {
            this.transtyp = value;
        }

        /**
         * Obtiene el valor de la propiedad instyp.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTYP() {
            return instyp;
        }

        /**
         * Define el valor de la propiedad instyp.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTYP(String value) {
            this.instyp = value;
        }

        /**
         * Obtiene el valor de la propiedad insno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSNO() {
            return insno;
        }

        /**
         * Define el valor de la propiedad insno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSNO(String value) {
            this.insno = value;
        }

        /**
         * Obtiene el valor de la propiedad chgdet.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHGDET() {
            return chgdet;
        }

        /**
         * Define el valor de la propiedad chgdet.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHGDET(String value) {
            this.chgdet = value;
        }

        /**
         * Obtiene el valor de la propiedad paymntdet1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMNTDET1() {
            return paymntdet1;
        }

        /**
         * Define el valor de la propiedad paymntdet1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMNTDET1(String value) {
            this.paymntdet1 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymntdet2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMNTDET2() {
            return paymntdet2;
        }

        /**
         * Define el valor de la propiedad paymntdet2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMNTDET2(String value) {
            this.paymntdet2 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymntdet3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMNTDET3() {
            return paymntdet3;
        }

        /**
         * Define el valor de la propiedad paymntdet3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMNTDET3(String value) {
            this.paymntdet3 = value;
        }

        /**
         * Obtiene el valor de la propiedad paymntdet4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYMNTDET4() {
            return paymntdet4;
        }

        /**
         * Define el valor de la propiedad paymntdet4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYMNTDET4(String value) {
            this.paymntdet4 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndtrrcvinfo1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDTRRCVINFO1() {
            return sndtrrcvinfo1;
        }

        /**
         * Define el valor de la propiedad sndtrrcvinfo1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDTRRCVINFO1(String value) {
            this.sndtrrcvinfo1 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndtrrcvinfo2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDTRRCVINFO2() {
            return sndtrrcvinfo2;
        }

        /**
         * Define el valor de la propiedad sndtrrcvinfo2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDTRRCVINFO2(String value) {
            this.sndtrrcvinfo2 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndtrrcvinfo3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDTRRCVINFO3() {
            return sndtrrcvinfo3;
        }

        /**
         * Define el valor de la propiedad sndtrrcvinfo3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDTRRCVINFO3(String value) {
            this.sndtrrcvinfo3 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndtrrcvinfo4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDTRRCVINFO4() {
            return sndtrrcvinfo4;
        }

        /**
         * Define el valor de la propiedad sndtrrcvinfo4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDTRRCVINFO4(String value) {
            this.sndtrrcvinfo4 = value;
        }

        /**
         * Obtiene el valor de la propiedad sndtrrcvinfo5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDTRRCVINFO5() {
            return sndtrrcvinfo5;
        }

        /**
         * Define el valor de la propiedad sndtrrcvinfo5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDTRRCVINFO5(String value) {
            this.sndtrrcvinfo5 = value;
        }

        /**
         * Obtiene el valor de la propiedad recvcvr.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRECVCVR() {
            return recvcvr;
        }

        /**
         * Define el valor de la propiedad recvcvr.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRECVCVR(String value) {
            this.recvcvr = value;
        }

        /**
         * Obtiene el valor de la propiedad receiver.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRECEIVER() {
            return receiver;
        }

        /**
         * Define el valor de la propiedad receiver.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRECEIVER(String value) {
            this.receiver = value;
        }

        /**
         * Obtiene el valor de la propiedad reiminst1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREIMINST1() {
            return reiminst1;
        }

        /**
         * Define el valor de la propiedad reiminst1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREIMINST1(String value) {
            this.reiminst1 = value;
        }

        /**
         * Obtiene el valor de la propiedad reiminst2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREIMINST2() {
            return reiminst2;
        }

        /**
         * Define el valor de la propiedad reiminst2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREIMINST2(String value) {
            this.reiminst2 = value;
        }

        /**
         * Obtiene el valor de la propiedad reiminst3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREIMINST3() {
            return reiminst3;
        }

        /**
         * Define el valor de la propiedad reiminst3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREIMINST3(String value) {
            this.reiminst3 = value;
        }

        /**
         * Obtiene el valor de la propiedad reiminst4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREIMINST4() {
            return reiminst4;
        }

        /**
         * Define el valor de la propiedad reiminst4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREIMINST4(String value) {
            this.reiminst4 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorrs1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRS1() {
            return rcvrcorrs1;
        }

        /**
         * Define el valor de la propiedad rcvrcorrs1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRS1(String value) {
            this.rcvrcorrs1 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorrs2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRS2() {
            return rcvrcorrs2;
        }

        /**
         * Define el valor de la propiedad rcvrcorrs2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRS2(String value) {
            this.rcvrcorrs2 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorrs3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRS3() {
            return rcvrcorrs3;
        }

        /**
         * Define el valor de la propiedad rcvrcorrs3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRS3(String value) {
            this.rcvrcorrs3 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorrs4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRS4() {
            return rcvrcorrs4;
        }

        /**
         * Define el valor de la propiedad rcvrcorrs4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRS4(String value) {
            this.rcvrcorrs4 = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY1() {
            return intermediary1;
        }

        /**
         * Define el valor de la propiedad intermediary1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY1(String value) {
            this.intermediary1 = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY2() {
            return intermediary2;
        }

        /**
         * Define el valor de la propiedad intermediary2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY2(String value) {
            this.intermediary2 = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY3() {
            return intermediary3;
        }

        /**
         * Define el valor de la propiedad intermediary3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY3(String value) {
            this.intermediary3 = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY4() {
            return intermediary4;
        }

        /**
         * Define el valor de la propiedad intermediary4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY4(String value) {
            this.intermediary4 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinst1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINST1() {
            return accwithinst1;
        }

        /**
         * Define el valor de la propiedad accwithinst1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINST1(String value) {
            this.accwithinst1 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinst2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINST2() {
            return accwithinst2;
        }

        /**
         * Define el valor de la propiedad accwithinst2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINST2(String value) {
            this.accwithinst2 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinst3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINST3() {
            return accwithinst3;
        }

        /**
         * Define el valor de la propiedad accwithinst3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINST3(String value) {
            this.accwithinst3 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinst4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINST4() {
            return accwithinst4;
        }

        /**
         * Define el valor de la propiedad accwithinst4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINST4(String value) {
            this.accwithinst4 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordinst1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDINST1() {
            return ordinst1;
        }

        /**
         * Define el valor de la propiedad ordinst1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDINST1(String value) {
            this.ordinst1 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordinst2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDINST2() {
            return ordinst2;
        }

        /**
         * Define el valor de la propiedad ordinst2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDINST2(String value) {
            this.ordinst2 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordinst3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDINST3() {
            return ordinst3;
        }

        /**
         * Define el valor de la propiedad ordinst3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDINST3(String value) {
            this.ordinst3 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordinst4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDINST4() {
            return ordinst4;
        }

        /**
         * Define el valor de la propiedad ordinst4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDINST4(String value) {
            this.ordinst4 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordcust1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDCUST1() {
            return ordcust1;
        }

        /**
         * Define el valor de la propiedad ordcust1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDCUST1(String value) {
            this.ordcust1 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordcust2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDCUST2() {
            return ordcust2;
        }

        /**
         * Define el valor de la propiedad ordcust2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDCUST2(String value) {
            this.ordcust2 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordcust3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDCUST3() {
            return ordcust3;
        }

        /**
         * Define el valor de la propiedad ordcust3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDCUST3(String value) {
            this.ordcust3 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordcust4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDCUST4() {
            return ordcust4;
        }

        /**
         * Define el valor de la propiedad ordcust4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDCUST4(String value) {
            this.ordcust4 = value;
        }

        /**
         * Obtiene el valor de la propiedad beninst1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENINST1() {
            return beninst1;
        }

        /**
         * Define el valor de la propiedad beninst1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENINST1(String value) {
            this.beninst1 = value;
        }

        /**
         * Obtiene el valor de la propiedad beninst2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENINST2() {
            return beninst2;
        }

        /**
         * Define el valor de la propiedad beninst2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENINST2(String value) {
            this.beninst2 = value;
        }

        /**
         * Obtiene el valor de la propiedad beninst3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENINST3() {
            return beninst3;
        }

        /**
         * Define el valor de la propiedad beninst3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENINST3(String value) {
            this.beninst3 = value;
        }

        /**
         * Obtiene el valor de la propiedad beninst4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENINST4() {
            return beninst4;
        }

        /**
         * Define el valor de la propiedad beninst4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENINST4(String value) {
            this.beninst4 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultben1.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBEN1() {
            return ultben1;
        }

        /**
         * Define el valor de la propiedad ultben1.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBEN1(String value) {
            this.ultben1 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultben2.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBEN2() {
            return ultben2;
        }

        /**
         * Define el valor de la propiedad ultben2.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBEN2(String value) {
            this.ultben2 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultben3.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBEN3() {
            return ultben3;
        }

        /**
         * Define el valor de la propiedad ultben3.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBEN3(String value) {
            this.ultben3 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultben4.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBEN4() {
            return ultben4;
        }

        /**
         * Define el valor de la propiedad ultben4.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBEN4(String value) {
            this.ultben4 = value;
        }

        /**
         * Obtiene el valor de la propiedad countracprefix.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRACPREFIX() {
            return countracprefix;
        }

        /**
         * Define el valor de la propiedad countracprefix.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRACPREFIX(String value) {
            this.countracprefix = value;
        }

        /**
         * Obtiene el valor de la propiedad countrprdcat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRPRDCAT() {
            return countrprdcat;
        }

        /**
         * Define el valor de la propiedad countrprdcat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRPRDCAT(String value) {
            this.countrprdcat = value;
        }

        /**
         * Obtiene el valor de la propiedad countrstid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRSTID() {
            return countrstid;
        }

        /**
         * Define el valor de la propiedad countrstid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRSTID(String value) {
            this.countrstid = value;
        }

        /**
         * Obtiene el valor de la propiedad source.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSOURCE() {
            return source;
        }

        /**
         * Define el valor de la propiedad source.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSOURCE(String value) {
            this.source = value;
        }

        /**
         * Obtiene el valor de la propiedad countrprybic.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRPRYBIC() {
            return countrprybic;
        }

        /**
         * Define el valor de la propiedad countrprybic.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRPRYBIC(String value) {
            this.countrprybic = value;
        }

        /**
         * Obtiene el valor de la propiedad countrpryacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRPRYACC() {
            return countrpryacc;
        }

        /**
         * Define el valor de la propiedad countrpryacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRPRYACC(String value) {
            this.countrpryacc = value;
        }

        /**
         * Obtiene el valor de la propiedad countrprynam.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRPRYNAM() {
            return countrprynam;
        }

        /**
         * Define el valor de la propiedad countrprynam.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRPRYNAM(String value) {
            this.countrprynam = value;
        }

        /**
         * Obtiene el valor de la propiedad agid.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAGID() {
            return agid;
        }

        /**
         * Define el valor de la propiedad agid.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAGID(String value) {
            this.agid = value;
        }

        /**
         * Obtiene el valor de la propiedad posacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPOSACC() {
            return posacc;
        }

        /**
         * Define el valor de la propiedad posacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPOSACC(String value) {
            this.posacc = value;
        }

        /**
         * Obtiene el valor de la propiedad countrflg.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCOUNTRFLG() {
            return countrflg;
        }

        /**
         * Define el valor de la propiedad countrflg.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCOUNTRFLG(String value) {
            this.countrflg = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorecv6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORECV6() {
            return sndrtorecv6;
        }

        /**
         * Define el valor de la propiedad sndrtorecv6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORECV6(String value) {
            this.sndrtorecv6 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinst5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINST5() {
            return accwithinst5;
        }

        /**
         * Define el valor de la propiedad accwithinst5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINST5(String value) {
            this.accwithinst5 = value;
        }

        /**
         * Obtiene el valor de la propiedad beninst5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENINST5() {
            return beninst5;
        }

        /**
         * Define el valor de la propiedad beninst5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENINST5(String value) {
            this.beninst5 = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY5() {
            return intermediary5;
        }

        /**
         * Define el valor de la propiedad intermediary5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY5(String value) {
            this.intermediary5 = value;
        }

        /**
         * Obtiene el valor de la propiedad reiminst5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREIMINST5() {
            return reiminst5;
        }

        /**
         * Define el valor de la propiedad reiminst5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREIMINST5(String value) {
            this.reiminst5 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcorrs15.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCORRS15() {
            return rcorrs15;
        }

        /**
         * Define el valor de la propiedad rcorrs15.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCORRS15(String value) {
            this.rcorrs15 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordcust5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDCUST5() {
            return ordcust5;
        }

        /**
         * Define el valor de la propiedad ordcust5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDCUST5(String value) {
            this.ordcust5 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordinst5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDINST5() {
            return ordinst5;
        }

        /**
         * Define el valor de la propiedad ordinst5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDINST5(String value) {
            this.ordinst5 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultben5.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBEN5() {
            return ultben5;
        }

        /**
         * Define el valor de la propiedad ultben5.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBEN5(String value) {
            this.ultben5 = value;
        }

        /**
         * Obtiene el valor de la propiedad drcrind.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRCRIND() {
            return drcrind;
        }

        /**
         * Define el valor de la propiedad drcrind.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRCRIND(String value) {
            this.drcrind = value;
        }

        /**
         * Obtiene el valor de la propiedad accdesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCDESC() {
            return accdesc;
        }

        /**
         * Define el valor de la propiedad accdesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCDESC(String value) {
            this.accdesc = value;
        }

        /**
         * Obtiene el valor de la propiedad orgexchrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getORGEXCHRATE() {
            return orgexchrate;
        }

        /**
         * Define el valor de la propiedad orgexchrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setORGEXCHRATE(BigDecimal value) {
            this.orgexchrate = value;
        }

        /**
         * Obtiene el valor de la propiedad negotiatedrate.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNEGOTIATEDRATE() {
            return negotiatedrate;
        }

        /**
         * Define el valor de la propiedad negotiatedrate.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNEGOTIATEDRATE(BigDecimal value) {
            this.negotiatedrate = value;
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
         * Obtiene el valor de la propiedad ordinst6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDINST6() {
            return ordinst6;
        }

        /**
         * Define el valor de la propiedad ordinst6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDINST6(String value) {
            this.ordinst6 = value;
        }

        /**
         * Obtiene el valor de la propiedad ordcust6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORDCUST6() {
            return ordcust6;
        }

        /**
         * Define el valor de la propiedad ordcust6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORDCUST6(String value) {
            this.ordcust6 = value;
        }

        /**
         * Obtiene el valor de la propiedad beninst6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBENINST6() {
            return beninst6;
        }

        /**
         * Define el valor de la propiedad beninst6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBENINST6(String value) {
            this.beninst6 = value;
        }

        /**
         * Obtiene el valor de la propiedad ultben6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getULTBEN6() {
            return ultben6;
        }

        /**
         * Define el valor de la propiedad ultben6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setULTBEN6(String value) {
            this.ultben6 = value;
        }

        /**
         * Obtiene el valor de la propiedad reiminst6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREIMINST6() {
            return reiminst6;
        }

        /**
         * Define el valor de la propiedad reiminst6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREIMINST6(String value) {
            this.reiminst6 = value;
        }

        /**
         * Obtiene el valor de la propiedad intermediary6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINTERMEDIARY6() {
            return intermediary6;
        }

        /**
         * Define el valor de la propiedad intermediary6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINTERMEDIARY6(String value) {
            this.intermediary6 = value;
        }

        /**
         * Obtiene el valor de la propiedad rcvrcorrs6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRCVRCORRS6() {
            return rcvrcorrs6;
        }

        /**
         * Define el valor de la propiedad rcvrcorrs6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRCVRCORRS6(String value) {
            this.rcvrcorrs6 = value;
        }

        /**
         * Obtiene el valor de la propiedad accwithinst6.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCWITHINST6() {
            return accwithinst6;
        }

        /**
         * Define el valor de la propiedad accwithinst6.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCWITHINST6(String value) {
            this.accwithinst6 = value;
        }

        /**
         * Obtiene el valor de la propiedad payablebank.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYABLEBANK() {
            return payablebank;
        }

        /**
         * Define el valor de la propiedad payablebank.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYABLEBANK(String value) {
            this.payablebank = value;
        }

        /**
         * Obtiene el valor de la propiedad waiveinstcharges.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getWAIVEINSTCHARGES() {
            return waiveinstcharges;
        }

        /**
         * Define el valor de la propiedad waiveinstcharges.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setWAIVEINSTCHARGES(String value) {
            this.waiveinstcharges = value;
        }

        /**
         * Obtiene el valor de la propiedad payablebranch.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPAYABLEBRANCH() {
            return payablebranch;
        }

        /**
         * Define el valor de la propiedad payablebranch.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPAYABLEBRANCH(String value) {
            this.payablebranch = value;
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
         * Obtiene el valor de la propiedad sndrtorcvrinfo1FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO1FORCOVER() {
            return sndrtorcvrinfo1FORCOVER;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo1FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO1FORCOVER(String value) {
            this.sndrtorcvrinfo1FORCOVER = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo2FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO2FORCOVER() {
            return sndrtorcvrinfo2FORCOVER;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo2FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO2FORCOVER(String value) {
            this.sndrtorcvrinfo2FORCOVER = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo3FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO3FORCOVER() {
            return sndrtorcvrinfo3FORCOVER;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo3FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO3FORCOVER(String value) {
            this.sndrtorcvrinfo3FORCOVER = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo4FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO4FORCOVER() {
            return sndrtorcvrinfo4FORCOVER;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo4FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO4FORCOVER(String value) {
            this.sndrtorcvrinfo4FORCOVER = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo5FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO5FORCOVER() {
            return sndrtorcvrinfo5FORCOVER;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo5FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO5FORCOVER(String value) {
            this.sndrtorcvrinfo5FORCOVER = value;
        }

        /**
         * Obtiene el valor de la propiedad sndrtorcvrinfo6FORCOVER.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSNDRTORCVRINFO6FORCOVER() {
            return sndrtorcvrinfo6FORCOVER;
        }

        /**
         * Define el valor de la propiedad sndrtorcvrinfo6FORCOVER.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSNDRTORCVRINFO6FORCOVER(String value) {
            this.sndrtorcvrinfo6FORCOVER = value;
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
         * {@link TFTxnSetlDtlsModifyIOType.ContractSettlement.SettlementDetail }
         * 
         * 
         * @return
         *     The value of the settlementDetail property.
         */
        public List<TFTxnSetlDtlsModifyIOType.ContractSettlement.SettlementDetail> getSettlementDetail() {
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
         *     {@link TFTxnSetlDtlsModifyIOType.ContractSettlement.LclClearing }
         *     
         */
        public TFTxnSetlDtlsModifyIOType.ContractSettlement.LclClearing getLclClearing() {
            return lclClearing;
        }

        /**
         * Define el valor de la propiedad lclClearing.
         * 
         * @param value
         *     allowed object is
         *     {@link TFTxnSetlDtlsModifyIOType.ContractSettlement.LclClearing }
         *     
         */
        public void setLclClearing(TFTxnSetlDtlsModifyIOType.ContractSettlement.LclClearing value) {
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
