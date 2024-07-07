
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
 *                   <element name="Cltbs-Notary-Confirm-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}NotaryConfirm-PK-Type" minOccurs="0"/>
 *                   <element name="Cltbs-Notary-Confirm-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}NotaryConfirm-Authorize-IO-Type" minOccurs="0"/>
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
@XmlRootElement(name = "AUTHORIZENOTARYCONFIRM_IOPK_RES")
public class AUTHORIZENOTARYCONFIRMIOPKRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected AUTHORIZENOTARYCONFIRMIOPKRES.FCUBSBODY fcubsbody;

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
     *     {@link AUTHORIZENOTARYCONFIRMIOPKRES.FCUBSBODY }
     *     
     */
    public AUTHORIZENOTARYCONFIRMIOPKRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link AUTHORIZENOTARYCONFIRMIOPKRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(AUTHORIZENOTARYCONFIRMIOPKRES.FCUBSBODY value) {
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
     *         <element name="Cltbs-Notary-Confirm-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}NotaryConfirm-PK-Type" minOccurs="0"/>
     *         <element name="Cltbs-Notary-Confirm-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}NotaryConfirm-Authorize-IO-Type" minOccurs="0"/>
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
        "cltbsNotaryConfirmPK",
        "cltbsNotaryConfirmIO",
        "fcubserrorresp",
        "fcubswarningresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Cltbs-Notary-Confirm-PK")
        protected NotaryConfirmPKType cltbsNotaryConfirmPK;
        @XmlElement(name = "Cltbs-Notary-Confirm-IO")
        protected NotaryConfirmAuthorizeIOType cltbsNotaryConfirmIO;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;

        /**
         * Obtiene el valor de la propiedad cltbsNotaryConfirmPK.
         * 
         * @return
         *     possible object is
         *     {@link NotaryConfirmPKType }
         *     
         */
        public NotaryConfirmPKType getCltbsNotaryConfirmPK() {
            return cltbsNotaryConfirmPK;
        }

        /**
         * Define el valor de la propiedad cltbsNotaryConfirmPK.
         * 
         * @param value
         *     allowed object is
         *     {@link NotaryConfirmPKType }
         *     
         */
        public void setCltbsNotaryConfirmPK(NotaryConfirmPKType value) {
            this.cltbsNotaryConfirmPK = value;
        }

        /**
         * Obtiene el valor de la propiedad cltbsNotaryConfirmIO.
         * 
         * @return
         *     possible object is
         *     {@link NotaryConfirmAuthorizeIOType }
         *     
         */
        public NotaryConfirmAuthorizeIOType getCltbsNotaryConfirmIO() {
            return cltbsNotaryConfirmIO;
        }

        /**
         * Define el valor de la propiedad cltbsNotaryConfirmIO.
         * 
         * @param value
         *     allowed object is
         *     {@link NotaryConfirmAuthorizeIOType }
         *     
         */
        public void setCltbsNotaryConfirmIO(NotaryConfirmAuthorizeIOType value) {
            this.cltbsNotaryConfirmIO = value;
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
