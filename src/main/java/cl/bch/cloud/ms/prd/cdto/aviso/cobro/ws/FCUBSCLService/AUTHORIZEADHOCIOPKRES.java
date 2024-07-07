
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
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
 *         <element name="FCUBS_HEADER" type="{http://fcubs.ofss.com/service/FCUBSCLService}FCUBS_HEADERType"/>
 *         <element name="FCUBS_BODY">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="Clvws-Adhoc-Charges-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}CL-Adhoc-PK-Type" minOccurs="0"/>
 *                   <element name="Clvws-Adhoc-Charges-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}CL-Adhoc-Authorize-IO-Type" minOccurs="0"/>
 *                   <element name="FCUBS_ERROR_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}ERRORType" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="FCUBS_WARNING_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}WARNINGType" maxOccurs="unbounded" minOccurs="0"/>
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
    "fcubsheader",
    "fcubsbody"
})
@XmlRootElement(name = "AUTHORIZEADHOC_IOPK_RES")
public class AUTHORIZEADHOCIOPKRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected AUTHORIZEADHOCIOPKRES.FCUBSBODY fcubsbody;

    /**
     * Obtiene el valor de la propiedad fcubsheader.
     * 
     * @return
     *     possible object is
     *     {@link FCUBSHEADERType }
     *     
     */
    public FCUBSHEADERType getFCUBSHEADER() {
        return fcubsheader;
    }

    /**
     * Define el valor de la propiedad fcubsheader.
     * 
     * @param value
     *     allowed object is
     *     {@link FCUBSHEADERType }
     *     
     */
    public void setFCUBSHEADER(FCUBSHEADERType value) {
        this.fcubsheader = value;
    }

    /**
     * Obtiene el valor de la propiedad fcubsbody.
     * 
     * @return
     *     possible object is
     *     {@link AUTHORIZEADHOCIOPKRES.FCUBSBODY }
     *     
     */
    public AUTHORIZEADHOCIOPKRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link AUTHORIZEADHOCIOPKRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(AUTHORIZEADHOCIOPKRES.FCUBSBODY value) {
        this.fcubsbody = value;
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
     *         <element name="Clvws-Adhoc-Charges-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}CL-Adhoc-PK-Type" minOccurs="0"/>
     *         <element name="Clvws-Adhoc-Charges-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}CL-Adhoc-Authorize-IO-Type" minOccurs="0"/>
     *         <element name="FCUBS_ERROR_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}ERRORType" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="FCUBS_WARNING_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}WARNINGType" maxOccurs="unbounded" minOccurs="0"/>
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
        "clvwsAdhocChargesPK",
        "clvwsAdhocChargesIO",
        "fcubserrorresp",
        "fcubswarningresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Clvws-Adhoc-Charges-PK")
        protected CLAdhocPKType clvwsAdhocChargesPK;
        @XmlElement(name = "Clvws-Adhoc-Charges-IO")
        protected CLAdhocAuthorizeIOType clvwsAdhocChargesIO;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;

        /**
         * Obtiene el valor de la propiedad clvwsAdhocChargesPK.
         * 
         * @return
         *     possible object is
         *     {@link CLAdhocPKType }
         *     
         */
        public CLAdhocPKType getClvwsAdhocChargesPK() {
            return clvwsAdhocChargesPK;
        }

        /**
         * Define el valor de la propiedad clvwsAdhocChargesPK.
         * 
         * @param value
         *     allowed object is
         *     {@link CLAdhocPKType }
         *     
         */
        public void setClvwsAdhocChargesPK(CLAdhocPKType value) {
            this.clvwsAdhocChargesPK = value;
        }

        /**
         * Obtiene el valor de la propiedad clvwsAdhocChargesIO.
         * 
         * @return
         *     possible object is
         *     {@link CLAdhocAuthorizeIOType }
         *     
         */
        public CLAdhocAuthorizeIOType getClvwsAdhocChargesIO() {
            return clvwsAdhocChargesIO;
        }

        /**
         * Define el valor de la propiedad clvwsAdhocChargesIO.
         * 
         * @param value
         *     allowed object is
         *     {@link CLAdhocAuthorizeIOType }
         *     
         */
        public void setClvwsAdhocChargesIO(CLAdhocAuthorizeIOType value) {
            this.clvwsAdhocChargesIO = value;
        }

        /**
         * Gets the value of the fcubserrorresp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the fcubserrorresp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFCUBSERRORRESP().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ERRORType }
         * 
         * 
         * @return
         *     The value of the fcubserrorresp property.
         */
        public List<ERRORType> getFCUBSERRORRESP() {
            if (fcubserrorresp == null) {
                fcubserrorresp = new ArrayList<>();
            }
            return this.fcubserrorresp;
        }

        /**
         * Gets the value of the fcubswarningresp property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the fcubswarningresp property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFCUBSWARNINGRESP().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link WARNINGType }
         * 
         * 
         * @return
         *     The value of the fcubswarningresp property.
         */
        public List<WARNINGType> getFCUBSWARNINGRESP() {
            if (fcubswarningresp == null) {
                fcubswarningresp = new ArrayList<>();
            }
            return this.fcubswarningresp;
        }

    }

}
