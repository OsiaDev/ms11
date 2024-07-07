
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para FCUBS_NotifHeaderType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="FCUBS_NotifHeaderType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="SOURCE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MSGID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="NOTIF_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="BRANCH" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="NOTIF_CODE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="DESTINATION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="MODULEID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FCUBS_NotifHeaderType", propOrder = {
    "source",
    "msgid",
    "notifrefno",
    "branch",
    "notifcode",
    "destination",
    "moduleid"
})
public class FCUBSNotifHeaderType {

    @XmlElement(name = "SOURCE")
    protected String source;
    @XmlElement(name = "MSGID", required = true)
    protected String msgid;
    @XmlElement(name = "NOTIF_REF_NO", required = true)
    protected String notifrefno;
    @XmlElement(name = "BRANCH", required = true)
    protected String branch;
    @XmlElement(name = "NOTIF_CODE", required = true)
    protected String notifcode;
    @XmlElement(name = "DESTINATION")
    protected String destination;
    @XmlElement(name = "MODULEID")
    protected String moduleid;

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
     * Obtiene el valor de la propiedad msgid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMSGID() {
        return msgid;
    }

    /**
     * Define el valor de la propiedad msgid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMSGID(String value) {
        this.msgid = value;
    }

    /**
     * Obtiene el valor de la propiedad notifrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNOTIFREFNO() {
        return notifrefno;
    }

    /**
     * Define el valor de la propiedad notifrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNOTIFREFNO(String value) {
        this.notifrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad branch.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBRANCH() {
        return branch;
    }

    /**
     * Define el valor de la propiedad branch.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBRANCH(String value) {
        this.branch = value;
    }

    /**
     * Obtiene el valor de la propiedad notifcode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNOTIFCODE() {
        return notifcode;
    }

    /**
     * Define el valor de la propiedad notifcode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNOTIFCODE(String value) {
        this.notifcode = value;
    }

    /**
     * Obtiene el valor de la propiedad destination.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDESTINATION() {
        return destination;
    }

    /**
     * Define el valor de la propiedad destination.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDESTINATION(String value) {
        this.destination = value;
    }

    /**
     * Obtiene el valor de la propiedad moduleid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMODULEID() {
        return moduleid;
    }

    /**
     * Define el valor de la propiedad moduleid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMODULEID(String value) {
        this.moduleid = value;
    }

}
