
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ProdTrfr-Modify-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="ProdTrfr-Modify-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="PRODUCT_CODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CURRENT_BRANCH_CODESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TARGET_BRANCH_CODESS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="TRANSFER_DATE" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/>
 *         <element name="TRANSFER_ID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CATGPRDDESC" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="CURRENT_BRANCH_NAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="TARGET_BRANCH_NAME" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="MAKER" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MAKERSTAMP" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="UDFDETAILS" type="{http://fcubs.ofss.com/service/FCUBSCLService}UDFDETAILSType2" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProdTrfr-Modify-IO-Type", propOrder = {
    "productcode",
    "currentbranchcodess",
    "targetbranchcodess",
    "transferdate",
    "transferid",
    "catgprddesc",
    "currentbranchname",
    "targetbranchname",
    "maker",
    "makerstamp",
    "udfdetails"
})
public class ProdTrfrModifyIOType {

    @XmlElement(name = "PRODUCT_CODE")
    protected String productcode;
    @XmlElement(name = "CURRENT_BRANCH_CODESS")
    protected String currentbranchcodess;
    @XmlElement(name = "TARGET_BRANCH_CODESS")
    protected String targetbranchcodess;
    @XmlElement(name = "TRANSFER_DATE")
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar transferdate;
    @XmlElement(name = "TRANSFER_ID", required = true)
    protected String transferid;
    @XmlElement(name = "CATGPRDDESC", required = true)
    protected String catgprddesc;
    @XmlElement(name = "CURRENT_BRANCH_NAME", required = true)
    protected String currentbranchname;
    @XmlElement(name = "TARGET_BRANCH_NAME", required = true)
    protected String targetbranchname;
    @XmlElement(name = "MAKER")
    protected String maker;
    @XmlElement(name = "MAKERSTAMP")
    protected String makerstamp;
    @XmlElement(name = "UDFDETAILS")
    protected List<UDFDETAILSType2> udfdetails;

    /**
     * Obtiene el valor de la propiedad productcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPRODUCTCODE() {
        return productcode;
    }

    /**
     * Define el valor de la propiedad productcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPRODUCTCODE(String value) {
        this.productcode = value;
    }

    /**
     * Obtiene el valor de la propiedad currentbranchcodess.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCURRENTBRANCHCODESS() {
        return currentbranchcodess;
    }

    /**
     * Define el valor de la propiedad currentbranchcodess.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCURRENTBRANCHCODESS(String value) {
        this.currentbranchcodess = value;
    }

    /**
     * Obtiene el valor de la propiedad targetbranchcodess.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTARGETBRANCHCODESS() {
        return targetbranchcodess;
    }

    /**
     * Define el valor de la propiedad targetbranchcodess.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTARGETBRANCHCODESS(String value) {
        this.targetbranchcodess = value;
    }

    /**
     * Obtiene el valor de la propiedad transferdate.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getTRANSFERDATE() {
        return transferdate;
    }

    /**
     * Define el valor de la propiedad transferdate.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setTRANSFERDATE(XMLGregorianCalendar value) {
        this.transferdate = value;
    }

    /**
     * Obtiene el valor de la propiedad transferid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTRANSFERID() {
        return transferid;
    }

    /**
     * Define el valor de la propiedad transferid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTRANSFERID(String value) {
        this.transferid = value;
    }

    /**
     * Obtiene el valor de la propiedad catgprddesc.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCATGPRDDESC() {
        return catgprddesc;
    }

    /**
     * Define el valor de la propiedad catgprddesc.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCATGPRDDESC(String value) {
        this.catgprddesc = value;
    }

    /**
     * Obtiene el valor de la propiedad currentbranchname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCURRENTBRANCHNAME() {
        return currentbranchname;
    }

    /**
     * Define el valor de la propiedad currentbranchname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCURRENTBRANCHNAME(String value) {
        this.currentbranchname = value;
    }

    /**
     * Obtiene el valor de la propiedad targetbranchname.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTARGETBRANCHNAME() {
        return targetbranchname;
    }

    /**
     * Define el valor de la propiedad targetbranchname.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTARGETBRANCHNAME(String value) {
        this.targetbranchname = value;
    }

    /**
     * Obtiene el valor de la propiedad maker.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKER() {
        return maker;
    }

    /**
     * Define el valor de la propiedad maker.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKER(String value) {
        this.maker = value;
    }

    /**
     * Obtiene el valor de la propiedad makerstamp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMAKERSTAMP() {
        return makerstamp;
    }

    /**
     * Define el valor de la propiedad makerstamp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMAKERSTAMP(String value) {
        this.makerstamp = value;
    }

    /**
     * Gets the value of the udfdetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the udfdetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUDFDETAILS().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link UDFDETAILSType2 }
     * 
     * 
     * @return
     *     The value of the udfdetails property.
     */
    public List<UDFDETAILSType2> getUDFDETAILS() {
        if (udfdetails == null) {
            udfdetails = new ArrayList<>();
        }
        return this.udfdetails;
    }

}
