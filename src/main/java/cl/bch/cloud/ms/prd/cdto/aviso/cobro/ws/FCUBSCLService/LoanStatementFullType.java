
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para LoanStatement-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="LoanStatement-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="AC_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="FROMDATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TOCALCDT" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="DCN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="SENTTOCUST" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "LoanStatement-Full-Type", propOrder = {
    "acno",
    "fromdate",
    "tocalcdt",
    "dcn",
    "senttocust",
    "msgtype"
})
public class LoanStatementFullType {

    @XmlElement(name = "AC_NO", required = true)
    protected String acno;
    @XmlElement(name = "FROMDATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar fromdate;
    @XmlElement(name = "TOCALCDT")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar tocalcdt;
    @XmlElement(name = "DCN")
    protected String dcn;
    @XmlElement(name = "SENTTOCUST")
    protected String senttocust;
    @XmlElement(name = "MSGTYPE")
    protected String msgtype;

    /**
     * Obtiene el valor de la propiedad acno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getACNO() {
        return acno;
    }

    /**
     * Define el valor de la propiedad acno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setACNO(String value) {
        this.acno = value;
    }

    /**
     * Obtiene el valor de la propiedad fromdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFROMDATE() {
        return fromdate;
    }

    /**
     * Define el valor de la propiedad fromdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFROMDATE(XMLGregorianCalendar value) {
        this.fromdate = value;
    }

    /**
     * Obtiene el valor de la propiedad tocalcdt.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTOCALCDT() {
        return tocalcdt;
    }

    /**
     * Define el valor de la propiedad tocalcdt.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTOCALCDT(XMLGregorianCalendar value) {
        this.tocalcdt = value;
    }

    /**
     * Obtiene el valor de la propiedad dcn.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDCN() {
        return dcn;
    }

    /**
     * Define el valor de la propiedad dcn.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDCN(String value) {
        this.dcn = value;
    }

    /**
     * Obtiene el valor de la propiedad senttocust.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSENTTOCUST() {
        return senttocust;
    }

    /**
     * Define el valor de la propiedad senttocust.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSENTTOCUST(String value) {
        this.senttocust = value;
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
