
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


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
 *         <element name="DRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRPAYMTMODE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRACCBRN" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="DRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="CRPRDACC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
    "drpaymtmode",
    "crpaymtmode",
    "draccbrn",
    "craccbrn",
    "drprdacc",
    "crprdacc"
})
@XmlRootElement(name = "COMPDET")
public class COMPDET {

    @XmlElement(name = "COMPNAME")
    protected String compname;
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

}
