
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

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
 * <p>Clase Java para ClSummary-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ClSummary-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CPTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="XREF" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TXNFLG" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CLSUMMARY" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="CPTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CHEQBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AMENDPAST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ATMFACILITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PASSBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="LIQDBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTOLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTOLIQRVPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="PARTLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="RETRIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TRKRECIALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TRKRECIMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="UDEROLLBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="SCHBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="TAXMAXMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="MINUNPAIDDUEDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLOVRMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLOVRTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="MATNOTIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="ROLLOVERCOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="FULLYPAIDINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="TOTCONDONEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                   <element name="NXTDUEDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="CUTOFFTRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="COMPBAL" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="COMPBALBRKUP" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="GLTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="LCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                             <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="ROLLCOMP" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Udf" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="NAME_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Ubf-Num" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="NAME_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *                           </sequence>
 *                         </restriction>
 *                       </complexContent>
 *                     </complexType>
 *                   </element>
 *                   <element name="Udf-Date" maxOccurs="unbounded" minOccurs="0">
 *                     <complexType>
 *                       <complexContent>
 *                         <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           <sequence>
 *                             <element name="NAME_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
@XmlType(name = "ClSummary-Full-Type", propOrder = {
    "cpty",
    "isavail",
    "xref",
    "txnflg",
    "accno",
    "altaccno",
    "clsummary"
})
public class ClSummaryFullType {

    @XmlElement(name = "CPTY")
    protected String cpty;
    @XmlElement(name = "ISAVAIL")
    protected String isavail;
    @XmlElement(name = "XREF")
    protected String xref;
    @XmlElement(name = "TXNFLG")
    protected String txnflg;
    @XmlElement(name = "ACCNO")
    protected String accno;
    @XmlElement(name = "ALTACCNO")
    protected String altaccno;
    @XmlElement(name = "CLSUMMARY")
    protected List<ClSummaryFullType.CLSUMMARY> clsummary;

    /**
     * Obtiene el valor de la propiedad cpty.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCPTY() {
        return cpty;
    }

    /**
     * Define el valor de la propiedad cpty.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCPTY(String value) {
        this.cpty = value;
    }

    /**
     * Obtiene el valor de la propiedad isavail.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getISAVAIL() {
        return isavail;
    }

    /**
     * Define el valor de la propiedad isavail.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setISAVAIL(String value) {
        this.isavail = value;
    }

    /**
     * Obtiene el valor de la propiedad xref.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getXREF() {
        return xref;
    }

    /**
     * Define el valor de la propiedad xref.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setXREF(String value) {
        this.xref = value;
    }

    /**
     * Obtiene el valor de la propiedad txnflg.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTXNFLG() {
        return txnflg;
    }

    /**
     * Define el valor de la propiedad txnflg.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTXNFLG(String value) {
        this.txnflg = value;
    }

    /**
     * Obtiene el valor de la propiedad accno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACCNO() {
        return accno;
    }

    /**
     * Define el valor de la propiedad accno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACCNO(String value) {
        this.accno = value;
    }

    /**
     * Obtiene el valor de la propiedad altaccno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getALTACCNO() {
        return altaccno;
    }

    /**
     * Define el valor de la propiedad altaccno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setALTACCNO(String value) {
        this.altaccno = value;
    }

    /**
     * Gets the value of the clsummary property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the clsummary property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCLSUMMARY().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ClSummaryFullType.CLSUMMARY }
     * 
     * 
     * @return
     *     The value of the clsummary property.
     */
    public List<ClSummaryFullType.CLSUMMARY> getCLSUMMARY() {
        if (clsummary == null) {
            clsummary = new ArrayList<>();
        }
        return this.clsummary;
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
     *         <element name="ACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ALTACCNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRD" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ISAVAIL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PRDCAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="VERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ESN" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="CPTY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUSTNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CCY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NETAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="EXCHRT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MATDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="BOOKDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ORIGSTDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CHEQBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AMENDPAST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ATMFACILITY" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PASSBOOK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="LIQDBACK" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTOLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTOLIQRVPMNT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="PARTLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="RETRIES" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TRKRECIALIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TRKRECIMLIQ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="UDEROLLBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="SPLAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="SCHBASIS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="AUTHSTAT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="TAXMAXMONTHS" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="MINUNPAIDDUEDATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLOVRMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLOVRTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="MATNOTIND" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="ROLLOVERCOUNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="FULLYPAIDINSTCNT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="TOTCONDONEAMT" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *         <element name="NXTDUEDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="CUTOFFTRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="COMPBAL" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="COMPBALBRKUP" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="GLTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="LCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                   <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="ROLLCOMP" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Udf" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="NAME_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Ubf-Num" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="NAME_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
     *                 </sequence>
     *               </restriction>
     *             </complexContent>
     *           </complexType>
     *         </element>
     *         <element name="Udf-Date" maxOccurs="unbounded" minOccurs="0">
     *           <complexType>
     *             <complexContent>
     *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 <sequence>
     *                   <element name="NAME_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
        "accno",
        "brn",
        "altaccno",
        "prd",
        "isavail",
        "prdcat",
        "verno",
        "status",
        "esn",
        "cpty",
        "custname",
        "ccy",
        "amount",
        "netamt",
        "exchrt",
        "valdt",
        "matdt",
        "bookdt",
        "origstdt",
        "cheqbook",
        "amendpast",
        "atmfacility",
        "passbook",
        "liqdback",
        "autoliq",
        "autoliqrvpmnt",
        "partliq",
        "retries",
        "trkrecialiq",
        "trkrecimliq",
        "uderollbasis",
        "splamt",
        "schbasis",
        "authstat",
        "taxmaxmonths",
        "minunpaidduedate",
        "rollovrmode",
        "rollovrtype",
        "matnotind",
        "rollovercount",
        "fullypaidinstcnt",
        "totcondoneamt",
        "nxtduedt",
        "drpaymtmode",
        "crpaymtmode",
        "draccbrn",
        "craccbrn",
        "drprdacc",
        "crprdacc",
        "cutofftrn",
        "compbal",
        "compbalbrkup",
        "rollcomp",
        "udf",
        "ubfNum",
        "udfDate"
    })
    public static class CLSUMMARY {

        @XmlElement(name = "ACCNO")
        protected String accno;
        @XmlElement(name = "BRN")
        protected String brn;
        @XmlElement(name = "ALTACCNO")
        protected String altaccno;
        @XmlElement(name = "PRD")
        protected String prd;
        @XmlElement(name = "ISAVAIL")
        protected String isavail;
        @XmlElement(name = "PRDCAT")
        protected String prdcat;
        @XmlElement(name = "VERNO")
        protected BigDecimal verno;
        @XmlElement(name = "STATUS")
        protected String status;
        @XmlElement(name = "ESN")
        protected BigDecimal esn;
        @XmlElement(name = "CPTY")
        protected String cpty;
        @XmlElement(name = "CUSTNAME")
        protected String custname;
        @XmlElement(name = "CCY")
        protected String ccy;
        @XmlElement(name = "AMOUNT")
        protected BigDecimal amount;
        @XmlElement(name = "NETAMT")
        protected BigDecimal netamt;
        @XmlElement(name = "EXCHRT")
        protected BigDecimal exchrt;
        @XmlElement(name = "VALDT")
        protected String valdt;
        @XmlElement(name = "MATDT")
        protected String matdt;
        @XmlElement(name = "BOOKDT")
        protected String bookdt;
        @XmlElement(name = "ORIGSTDT")
        protected String origstdt;
        @XmlElement(name = "CHEQBOOK")
        protected String cheqbook;
        @XmlElement(name = "AMENDPAST")
        protected String amendpast;
        @XmlElement(name = "ATMFACILITY")
        protected String atmfacility;
        @XmlElement(name = "PASSBOOK")
        protected String passbook;
        @XmlElement(name = "LIQDBACK")
        protected String liqdback;
        @XmlElement(name = "AUTOLIQ")
        protected String autoliq;
        @XmlElement(name = "AUTOLIQRVPMNT")
        protected String autoliqrvpmnt;
        @XmlElement(name = "PARTLIQ")
        protected String partliq;
        @XmlElement(name = "RETRIES")
        protected BigDecimal retries;
        @XmlElement(name = "TRKRECIALIQ")
        protected String trkrecialiq;
        @XmlElement(name = "TRKRECIMLIQ")
        protected String trkrecimliq;
        @XmlElement(name = "UDEROLLBASIS")
        protected String uderollbasis;
        @XmlElement(name = "SPLAMT")
        protected BigDecimal splamt;
        @XmlElement(name = "SCHBASIS")
        protected String schbasis;
        @XmlElement(name = "AUTHSTAT")
        protected String authstat;
        @XmlElement(name = "TAXMAXMONTHS")
        protected BigDecimal taxmaxmonths;
        @XmlElement(name = "MINUNPAIDDUEDATE")
        protected String minunpaidduedate;
        @XmlElement(name = "ROLLOVRMODE")
        protected String rollovrmode;
        @XmlElement(name = "ROLLOVRTYPE")
        protected String rollovrtype;
        @XmlElement(name = "MATNOTIND")
        protected String matnotind;
        @XmlElement(name = "ROLLOVERCOUNT")
        protected BigDecimal rollovercount;
        @XmlElement(name = "FULLYPAIDINSTCNT")
        protected BigDecimal fullypaidinstcnt;
        @XmlElement(name = "TOTCONDONEAMT")
        protected BigDecimal totcondoneamt;
        @XmlElement(name = "NXTDUEDT")
        protected String nxtduedt;
        @XmlElement(name = "DRPAYMTMODE")
        protected String drpaymtmode;
        @XmlElement(name = "CRPAYMTMODE")
        protected String crpaymtmode;
        @XmlElement(name = "DRACCBRN")
        protected String draccbrn;
        @XmlElement(name = "CRACCBRN")
        protected String craccbrn;
        @XmlElement(name = "DRPRDACC")
        protected String drprdacc;
        @XmlElement(name = "CRPRDACC")
        protected String crprdacc;
        @XmlElement(name = "CUTOFFTRN")
        protected String cutofftrn;
        @XmlElement(name = "COMPBAL")
        protected List<ClSummaryFullType.CLSUMMARY.COMPBAL> compbal;
        @XmlElement(name = "COMPBALBRKUP")
        protected List<ClSummaryFullType.CLSUMMARY.COMPBALBRKUP> compbalbrkup;
        @XmlElement(name = "ROLLCOMP")
        protected List<ClSummaryFullType.CLSUMMARY.ROLLCOMP> rollcomp;
        @XmlElement(name = "Udf")
        protected List<ClSummaryFullType.CLSUMMARY.Udf> udf;
        @XmlElement(name = "Ubf-Num")
        protected List<ClSummaryFullType.CLSUMMARY.UbfNum> ubfNum;
        @XmlElement(name = "Udf-Date")
        protected List<ClSummaryFullType.CLSUMMARY.UdfDate> udfDate;

        /**
         * Obtiene el valor de la propiedad accno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getACCNO() {
            return accno;
        }

        /**
         * Define el valor de la propiedad accno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setACCNO(String value) {
            this.accno = value;
        }

        /**
         * Obtiene el valor de la propiedad brn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBRN() {
            return brn;
        }

        /**
         * Define el valor de la propiedad brn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBRN(String value) {
            this.brn = value;
        }

        /**
         * Obtiene el valor de la propiedad altaccno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getALTACCNO() {
            return altaccno;
        }

        /**
         * Define el valor de la propiedad altaccno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setALTACCNO(String value) {
            this.altaccno = value;
        }

        /**
         * Obtiene el valor de la propiedad prd.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRD() {
            return prd;
        }

        /**
         * Define el valor de la propiedad prd.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRD(String value) {
            this.prd = value;
        }

        /**
         * Obtiene el valor de la propiedad isavail.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getISAVAIL() {
            return isavail;
        }

        /**
         * Define el valor de la propiedad isavail.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setISAVAIL(String value) {
            this.isavail = value;
        }

        /**
         * Obtiene el valor de la propiedad prdcat.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPRDCAT() {
            return prdcat;
        }

        /**
         * Define el valor de la propiedad prdcat.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPRDCAT(String value) {
            this.prdcat = value;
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
         * Obtiene el valor de la propiedad status.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSTATUS() {
            return status;
        }

        /**
         * Define el valor de la propiedad status.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSTATUS(String value) {
            this.status = value;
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
         * Obtiene el valor de la propiedad cpty.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCPTY() {
            return cpty;
        }

        /**
         * Define el valor de la propiedad cpty.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCPTY(String value) {
            this.cpty = value;
        }

        /**
         * Obtiene el valor de la propiedad custname.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUSTNAME() {
            return custname;
        }

        /**
         * Define el valor de la propiedad custname.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUSTNAME(String value) {
            this.custname = value;
        }

        /**
         * Obtiene el valor de la propiedad ccy.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCCY() {
            return ccy;
        }

        /**
         * Define el valor de la propiedad ccy.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCCY(String value) {
            this.ccy = value;
        }

        /**
         * Obtiene el valor de la propiedad amount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getAMOUNT() {
            return amount;
        }

        /**
         * Define el valor de la propiedad amount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setAMOUNT(BigDecimal value) {
            this.amount = value;
        }

        /**
         * Obtiene el valor de la propiedad netamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getNETAMT() {
            return netamt;
        }

        /**
         * Define el valor de la propiedad netamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setNETAMT(BigDecimal value) {
            this.netamt = value;
        }

        /**
         * Obtiene el valor de la propiedad exchrt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getEXCHRT() {
            return exchrt;
        }

        /**
         * Define el valor de la propiedad exchrt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setEXCHRT(BigDecimal value) {
            this.exchrt = value;
        }

        /**
         * Obtiene el valor de la propiedad valdt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getVALDT() {
            return valdt;
        }

        /**
         * Define el valor de la propiedad valdt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setVALDT(String value) {
            this.valdt = value;
        }

        /**
         * Obtiene el valor de la propiedad matdt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMATDT() {
            return matdt;
        }

        /**
         * Define el valor de la propiedad matdt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMATDT(String value) {
            this.matdt = value;
        }

        /**
         * Obtiene el valor de la propiedad bookdt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBOOKDT() {
            return bookdt;
        }

        /**
         * Define el valor de la propiedad bookdt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBOOKDT(String value) {
            this.bookdt = value;
        }

        /**
         * Obtiene el valor de la propiedad origstdt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getORIGSTDT() {
            return origstdt;
        }

        /**
         * Define el valor de la propiedad origstdt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setORIGSTDT(String value) {
            this.origstdt = value;
        }

        /**
         * Obtiene el valor de la propiedad cheqbook.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCHEQBOOK() {
            return cheqbook;
        }

        /**
         * Define el valor de la propiedad cheqbook.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCHEQBOOK(String value) {
            this.cheqbook = value;
        }

        /**
         * Obtiene el valor de la propiedad amendpast.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAMENDPAST() {
            return amendpast;
        }

        /**
         * Define el valor de la propiedad amendpast.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAMENDPAST(String value) {
            this.amendpast = value;
        }

        /**
         * Obtiene el valor de la propiedad atmfacility.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getATMFACILITY() {
            return atmfacility;
        }

        /**
         * Define el valor de la propiedad atmfacility.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setATMFACILITY(String value) {
            this.atmfacility = value;
        }

        /**
         * Obtiene el valor de la propiedad passbook.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPASSBOOK() {
            return passbook;
        }

        /**
         * Define el valor de la propiedad passbook.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPASSBOOK(String value) {
            this.passbook = value;
        }

        /**
         * Obtiene el valor de la propiedad liqdback.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLIQDBACK() {
            return liqdback;
        }

        /**
         * Define el valor de la propiedad liqdback.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLIQDBACK(String value) {
            this.liqdback = value;
        }

        /**
         * Obtiene el valor de la propiedad autoliq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTOLIQ() {
            return autoliq;
        }

        /**
         * Define el valor de la propiedad autoliq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTOLIQ(String value) {
            this.autoliq = value;
        }

        /**
         * Obtiene el valor de la propiedad autoliqrvpmnt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAUTOLIQRVPMNT() {
            return autoliqrvpmnt;
        }

        /**
         * Define el valor de la propiedad autoliqrvpmnt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAUTOLIQRVPMNT(String value) {
            this.autoliqrvpmnt = value;
        }

        /**
         * Obtiene el valor de la propiedad partliq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPARTLIQ() {
            return partliq;
        }

        /**
         * Define el valor de la propiedad partliq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPARTLIQ(String value) {
            this.partliq = value;
        }

        /**
         * Obtiene el valor de la propiedad retries.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getRETRIES() {
            return retries;
        }

        /**
         * Define el valor de la propiedad retries.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setRETRIES(BigDecimal value) {
            this.retries = value;
        }

        /**
         * Obtiene el valor de la propiedad trkrecialiq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRKRECIALIQ() {
            return trkrecialiq;
        }

        /**
         * Define el valor de la propiedad trkrecialiq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRKRECIALIQ(String value) {
            this.trkrecialiq = value;
        }

        /**
         * Obtiene el valor de la propiedad trkrecimliq.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTRKRECIMLIQ() {
            return trkrecimliq;
        }

        /**
         * Define el valor de la propiedad trkrecimliq.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTRKRECIMLIQ(String value) {
            this.trkrecimliq = value;
        }

        /**
         * Obtiene el valor de la propiedad uderollbasis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUDEROLLBASIS() {
            return uderollbasis;
        }

        /**
         * Define el valor de la propiedad uderollbasis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUDEROLLBASIS(String value) {
            this.uderollbasis = value;
        }

        /**
         * Obtiene el valor de la propiedad splamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getSPLAMT() {
            return splamt;
        }

        /**
         * Define el valor de la propiedad splamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setSPLAMT(BigDecimal value) {
            this.splamt = value;
        }

        /**
         * Obtiene el valor de la propiedad schbasis.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSCHBASIS() {
            return schbasis;
        }

        /**
         * Define el valor de la propiedad schbasis.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSCHBASIS(String value) {
            this.schbasis = value;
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
         * Obtiene el valor de la propiedad taxmaxmonths.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTAXMAXMONTHS() {
            return taxmaxmonths;
        }

        /**
         * Define el valor de la propiedad taxmaxmonths.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTAXMAXMONTHS(BigDecimal value) {
            this.taxmaxmonths = value;
        }

        /**
         * Obtiene el valor de la propiedad minunpaidduedate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMINUNPAIDDUEDATE() {
            return minunpaidduedate;
        }

        /**
         * Define el valor de la propiedad minunpaidduedate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMINUNPAIDDUEDATE(String value) {
            this.minunpaidduedate = value;
        }

        /**
         * Obtiene el valor de la propiedad rollovrmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLOVRMODE() {
            return rollovrmode;
        }

        /**
         * Define el valor de la propiedad rollovrmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLOVRMODE(String value) {
            this.rollovrmode = value;
        }

        /**
         * Obtiene el valor de la propiedad rollovrtype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getROLLOVRTYPE() {
            return rollovrtype;
        }

        /**
         * Define el valor de la propiedad rollovrtype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setROLLOVRTYPE(String value) {
            this.rollovrtype = value;
        }

        /**
         * Obtiene el valor de la propiedad matnotind.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMATNOTIND() {
            return matnotind;
        }

        /**
         * Define el valor de la propiedad matnotind.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMATNOTIND(String value) {
            this.matnotind = value;
        }

        /**
         * Obtiene el valor de la propiedad rollovercount.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getROLLOVERCOUNT() {
            return rollovercount;
        }

        /**
         * Define el valor de la propiedad rollovercount.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setROLLOVERCOUNT(BigDecimal value) {
            this.rollovercount = value;
        }

        /**
         * Obtiene el valor de la propiedad fullypaidinstcnt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getFULLYPAIDINSTCNT() {
            return fullypaidinstcnt;
        }

        /**
         * Define el valor de la propiedad fullypaidinstcnt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setFULLYPAIDINSTCNT(BigDecimal value) {
            this.fullypaidinstcnt = value;
        }

        /**
         * Obtiene el valor de la propiedad totcondoneamt.
         * 
         * @return
         *     possible object is
         *     {@link BigDecimal }
         *     
         */
        public BigDecimal getTOTCONDONEAMT() {
            return totcondoneamt;
        }

        /**
         * Define el valor de la propiedad totcondoneamt.
         * 
         * @param value
         *     allowed object is
         *     {@link BigDecimal }
         *     
         */
        public void setTOTCONDONEAMT(BigDecimal value) {
            this.totcondoneamt = value;
        }

        /**
         * Obtiene el valor de la propiedad nxtduedt.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNXTDUEDT() {
            return nxtduedt;
        }

        /**
         * Define el valor de la propiedad nxtduedt.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNXTDUEDT(String value) {
            this.nxtduedt = value;
        }

        /**
         * Obtiene el valor de la propiedad drpaymtmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPAYMTMODE() {
            return drpaymtmode;
        }

        /**
         * Define el valor de la propiedad drpaymtmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPAYMTMODE(String value) {
            this.drpaymtmode = value;
        }

        /**
         * Obtiene el valor de la propiedad crpaymtmode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPAYMTMODE() {
            return crpaymtmode;
        }

        /**
         * Define el valor de la propiedad crpaymtmode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPAYMTMODE(String value) {
            this.crpaymtmode = value;
        }

        /**
         * Obtiene el valor de la propiedad draccbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRACCBRN() {
            return draccbrn;
        }

        /**
         * Define el valor de la propiedad draccbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRACCBRN(String value) {
            this.draccbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad craccbrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRACCBRN() {
            return craccbrn;
        }

        /**
         * Define el valor de la propiedad craccbrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRACCBRN(String value) {
            this.craccbrn = value;
        }

        /**
         * Obtiene el valor de la propiedad drprdacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDRPRDACC() {
            return drprdacc;
        }

        /**
         * Define el valor de la propiedad drprdacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDRPRDACC(String value) {
            this.drprdacc = value;
        }

        /**
         * Obtiene el valor de la propiedad crprdacc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCRPRDACC() {
            return crprdacc;
        }

        /**
         * Define el valor de la propiedad crprdacc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCRPRDACC(String value) {
            this.crprdacc = value;
        }

        /**
         * Obtiene el valor de la propiedad cutofftrn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCUTOFFTRN() {
            return cutofftrn;
        }

        /**
         * Define el valor de la propiedad cutofftrn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCUTOFFTRN(String value) {
            this.cutofftrn = value;
        }

        /**
         * Gets the value of the compbal property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compbal property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPBAL().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ClSummaryFullType.CLSUMMARY.COMPBAL }
         * 
         * 
         * @return
         *     The value of the compbal property.
         */
        public List<ClSummaryFullType.CLSUMMARY.COMPBAL> getCOMPBAL() {
            if (compbal == null) {
                compbal = new ArrayList<>();
            }
            return this.compbal;
        }

        /**
         * Gets the value of the compbalbrkup property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the compbalbrkup property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCOMPBALBRKUP().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ClSummaryFullType.CLSUMMARY.COMPBALBRKUP }
         * 
         * 
         * @return
         *     The value of the compbalbrkup property.
         */
        public List<ClSummaryFullType.CLSUMMARY.COMPBALBRKUP> getCOMPBALBRKUP() {
            if (compbalbrkup == null) {
                compbalbrkup = new ArrayList<>();
            }
            return this.compbalbrkup;
        }

        /**
         * Gets the value of the rollcomp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the rollcomp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getROLLCOMP().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ClSummaryFullType.CLSUMMARY.ROLLCOMP }
         * 
         * 
         * @return
         *     The value of the rollcomp property.
         */
        public List<ClSummaryFullType.CLSUMMARY.ROLLCOMP> getROLLCOMP() {
            if (rollcomp == null) {
                rollcomp = new ArrayList<>();
            }
            return this.rollcomp;
        }

        /**
         * Gets the value of the udf property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the udf property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUdf().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ClSummaryFullType.CLSUMMARY.Udf }
         * 
         * 
         * @return
         *     The value of the udf property.
         */
        public List<ClSummaryFullType.CLSUMMARY.Udf> getUdf() {
            if (udf == null) {
                udf = new ArrayList<>();
            }
            return this.udf;
        }

        /**
         * Gets the value of the ubfNum property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the ubfNum property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUbfNum().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ClSummaryFullType.CLSUMMARY.UbfNum }
         * 
         * 
         * @return
         *     The value of the ubfNum property.
         */
        public List<ClSummaryFullType.CLSUMMARY.UbfNum> getUbfNum() {
            if (ubfNum == null) {
                ubfNum = new ArrayList<>();
            }
            return this.ubfNum;
        }

        /**
         * Gets the value of the udfDate property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the udfDate property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getUdfDate().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ClSummaryFullType.CLSUMMARY.UdfDate }
         * 
         * 
         * @return
         *     The value of the udfDate property.
         */
        public List<ClSummaryFullType.CLSUMMARY.UdfDate> getUdfDate() {
            if (udfDate == null) {
                udfDate = new ArrayList<>();
            }
            return this.udfDate;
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
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="VALDT" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "compname",
            "balance",
            "valdt"
        })
        public static class COMPBAL {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "BALANCE")
            protected BigDecimal balance;
            @XmlElement(name = "VALDT")
            protected String valdt;

            /**
             * Obtiene el valor de la propiedad compname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPNAME() {
                return compname;
            }

            /**
             * Define el valor de la propiedad compname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPNAME(String value) {
                this.compname = value;
            }

            /**
             * Obtiene el valor de la propiedad balance.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getBALANCE() {
                return balance;
            }

            /**
             * Define el valor de la propiedad balance.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setBALANCE(BigDecimal value) {
                this.balance = value;
            }

            /**
             * Obtiene el valor de la propiedad valdt.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getVALDT() {
                return valdt;
            }

            /**
             * Define el valor de la propiedad valdt.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setVALDT(String value) {
                this.valdt = value;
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
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GLCODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="GLTYPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="BALANCE" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="LCYBAL" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
         *         <element name="STATUS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "compname",
            "glcode",
            "gltype",
            "balance",
            "lcybal",
            "status"
        })
        public static class COMPBALBRKUP {

            @XmlElement(name = "COMPNAME")
            protected String compname;
            @XmlElement(name = "GLCODE")
            protected String glcode;
            @XmlElement(name = "GLTYPE")
            protected String gltype;
            @XmlElement(name = "BALANCE")
            protected BigDecimal balance;
            @XmlElement(name = "LCYBAL")
            protected BigDecimal lcybal;
            @XmlElement(name = "STATUS")
            protected String status;

            /**
             * Obtiene el valor de la propiedad compname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPNAME() {
                return compname;
            }

            /**
             * Define el valor de la propiedad compname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPNAME(String value) {
                this.compname = value;
            }

            /**
             * Obtiene el valor de la propiedad glcode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGLCODE() {
                return glcode;
            }

            /**
             * Define el valor de la propiedad glcode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGLCODE(String value) {
                this.glcode = value;
            }

            /**
             * Obtiene el valor de la propiedad gltype.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getGLTYPE() {
                return gltype;
            }

            /**
             * Define el valor de la propiedad gltype.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setGLTYPE(String value) {
                this.gltype = value;
            }

            /**
             * Obtiene el valor de la propiedad balance.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getBALANCE() {
                return balance;
            }

            /**
             * Define el valor de la propiedad balance.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setBALANCE(BigDecimal value) {
                this.balance = value;
            }

            /**
             * Obtiene el valor de la propiedad lcybal.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getLCYBAL() {
                return lcybal;
            }

            /**
             * Define el valor de la propiedad lcybal.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setLCYBAL(BigDecimal value) {
                this.lcybal = value;
            }

            /**
             * Obtiene el valor de la propiedad status.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSTATUS() {
                return status;
            }

            /**
             * Define el valor de la propiedad status.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSTATUS(String value) {
                this.status = value;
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
         *         <element name="COMPNAME" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "compname"
        })
        public static class ROLLCOMP {

            @XmlElement(name = "COMPNAME")
            protected String compname;

            /**
             * Obtiene el valor de la propiedad compname.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCOMPNAME() {
                return compname;
            }

            /**
             * Define el valor de la propiedad compname.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCOMPNAME(String value) {
                this.compname = value;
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
         *         <element name="NAME_FIELD_NUM" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FIELD_NUMBER_1" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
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
            "namefieldnum",
            "fieldnumber1"
        })
        public static class UbfNum {

            @XmlElement(name = "NAME_FIELD_NUM")
            protected String namefieldnum;
            @XmlElement(name = "FIELD_NUMBER_1")
            protected BigDecimal fieldnumber1;

            /**
             * Obtiene el valor de la propiedad namefieldnum.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getNAMEFIELDNUM() {
                return namefieldnum;
            }

            /**
             * Define el valor de la propiedad namefieldnum.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setNAMEFIELDNUM(String value) {
                this.namefieldnum = value;
            }

            /**
             * Obtiene el valor de la propiedad fieldnumber1.
             * 
             * @return
             *     possible object is
             *     {@link BigDecimal }
             *     
             */
            public BigDecimal getFIELDNUMBER1() {
                return fieldnumber1;
            }

            /**
             * Define el valor de la propiedad fieldnumber1.
             * 
             * @param value
             *     allowed object is
             *     {@link BigDecimal }
             *     
             */
            public void setFIELDNUMBER1(BigDecimal value) {
                this.fieldnumber1 = value;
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
         *         <element name="NAME_FIELD_CHAR" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FIELD_CHAR_1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "namefieldchar",
            "fieldchar1"
        })
        public static class Udf {

            @XmlElement(name = "NAME_FIELD_CHAR")
            protected String namefieldchar;
            @XmlElement(name = "FIELD_CHAR_1")
            protected String fieldchar1;

            /**
             * Obtiene el valor de la propiedad namefieldchar.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getNAMEFIELDCHAR() {
                return namefieldchar;
            }

            /**
             * Define el valor de la propiedad namefieldchar.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setNAMEFIELDCHAR(String value) {
                this.namefieldchar = value;
            }

            /**
             * Obtiene el valor de la propiedad fieldchar1.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFIELDCHAR1() {
                return fieldchar1;
            }

            /**
             * Define el valor de la propiedad fieldchar1.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFIELDCHAR1(String value) {
                this.fieldchar1 = value;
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
         *         <element name="NAME_FIELD_DATE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         <element name="FIELD_DATE_1" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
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
            "namefielddate",
            "fielddate1"
        })
        public static class UdfDate {

            @XmlElement(name = "NAME_FIELD_DATE")
            protected String namefielddate;
            @XmlElement(name = "FIELD_DATE_1")
            @XmlSchemaType(name = "date")
            protected XMLGregorianCalendar fielddate1;

            /**
             * Obtiene el valor de la propiedad namefielddate.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getNAMEFIELDDATE() {
                return namefielddate;
            }

            /**
             * Define el valor de la propiedad namefielddate.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setNAMEFIELDDATE(String value) {
                this.namefielddate = value;
            }

            /**
             * Obtiene el valor de la propiedad fielddate1.
             * 
             * @return
             *     possible object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public XMLGregorianCalendar getFIELDDATE1() {
                return fielddate1;
            }

            /**
             * Define el valor de la propiedad fielddate1.
             * 
             * @param value
             *     allowed object is
             *     {@link XMLGregorianCalendar }
             *     
             */
            public void setFIELDDATE1(XMLGregorianCalendar value) {
                this.fielddate1 = value;
            }

        }

    }

}
