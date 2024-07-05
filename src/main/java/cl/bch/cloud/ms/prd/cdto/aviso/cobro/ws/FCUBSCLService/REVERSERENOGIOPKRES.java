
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
 *                   <element name="RENOG-REV-RES" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRenogFSResponce" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-RENOG-REV-REQ" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRenog" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-RENOG-REV-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRenog" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-RENOG-REV-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRenogPK" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="FCUBS_WARNING_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}WARNINGType" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="FCUBS_ERROR_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}ERRORType" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlRootElement(name = "REVERSERENOG_IOPK_RES")
public class REVERSERENOGIOPKRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected REVERSERENOGIOPKRES.FCUBSBODY fcubsbody;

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
     *     {@link REVERSERENOGIOPKRES.FCUBSBODY }
     *     
     */
    public REVERSERENOGIOPKRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link REVERSERENOGIOPKRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(REVERSERENOGIOPKRES.FCUBSBODY value) {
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
     *         <element name="RENOG-REV-RES" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRenogFSResponce" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-RENOG-REV-REQ" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRenog" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-RENOG-REV-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRenog" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-RENOG-REV-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRenogPK" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="FCUBS_WARNING_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}WARNINGType" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="FCUBS_ERROR_RESP" type="{http://fcubs.ofss.com/service/FCUBSCLService}ERRORType" maxOccurs="unbounded" minOccurs="0"/>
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
        "renogrevres",
        "clrenogrevreq",
        "clrenogrevreqio",
        "clrenogrevreqpk",
        "fcubswarningresp",
        "fcubserrorresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "RENOG-REV-RES")
        protected List<ReverseRenogFSResponce> renogrevres;
        @XmlElement(name = "CL-RENOG-REV-REQ")
        protected List<ReverseRenog> clrenogrevreq;
        @XmlElement(name = "CL-RENOG-REV-REQ-IO")
        protected List<ReverseRenog> clrenogrevreqio;
        @XmlElement(name = "CL-RENOG-REV-REQ-PK")
        protected List<ReverseRenogPK> clrenogrevreqpk;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;

        /**
         * Gets the value of the renogrevres property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the renogrevres property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRENOGREVRES().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReverseRenogFSResponce }
         * 
         * 
         * @return
         *     The value of the renogrevres property.
         */
        public List<ReverseRenogFSResponce> getRENOGREVRES() {
            if (renogrevres == null) {
                renogrevres = new ArrayList<>();
            }
            return this.renogrevres;
        }

        /**
         * Gets the value of the clrenogrevreq property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrenogrevreq property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLRENOGREVREQ().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReverseRenog }
         * 
         * 
         * @return
         *     The value of the clrenogrevreq property.
         */
        public List<ReverseRenog> getCLRENOGREVREQ() {
            if (clrenogrevreq == null) {
                clrenogrevreq = new ArrayList<>();
            }
            return this.clrenogrevreq;
        }

        /**
         * Gets the value of the clrenogrevreqio property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrenogrevreqio property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLRENOGREVREQIO().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReverseRenog }
         * 
         * 
         * @return
         *     The value of the clrenogrevreqio property.
         */
        public List<ReverseRenog> getCLRENOGREVREQIO() {
            if (clrenogrevreqio == null) {
                clrenogrevreqio = new ArrayList<>();
            }
            return this.clrenogrevreqio;
        }

        /**
         * Gets the value of the clrenogrevreqpk property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrenogrevreqpk property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLRENOGREVREQPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReverseRenogPK }
         * 
         * 
         * @return
         *     The value of the clrenogrevreqpk property.
         */
        public List<ReverseRenogPK> getCLRENOGREVREQPK() {
            if (clrenogrevreqpk == null) {
                clrenogrevreqpk = new ArrayList<>();
            }
            return this.clrenogrevreqpk;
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

    }

}
