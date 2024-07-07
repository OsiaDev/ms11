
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
 *                   <element name="ROLLOVER-REV-RES" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRolloverFSResponce" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-ROLLOVER-REV-REQ" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRollover" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-ROLLOVER-REV-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRollover" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-ROLLOVER-REV-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRolloverPK" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlRootElement(name = "REVERSEROLLOVER_IOPK_RES")
public class REVERSEROLLOVERIOPKRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected REVERSEROLLOVERIOPKRES.FCUBSBODY fcubsbody;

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
     *     {@link REVERSEROLLOVERIOPKRES.FCUBSBODY }
     *     
     */
    public REVERSEROLLOVERIOPKRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link REVERSEROLLOVERIOPKRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(REVERSEROLLOVERIOPKRES.FCUBSBODY value) {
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
     *         <element name="ROLLOVER-REV-RES" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRolloverFSResponce" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-ROLLOVER-REV-REQ" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRollover" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-ROLLOVER-REV-REQ-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRollover" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-ROLLOVER-REV-REQ-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}ReverseRolloverPK" maxOccurs="unbounded" minOccurs="0"/>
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
        "rolloverrevres",
        "clrolloverrevreq",
        "clrolloverrevreqio",
        "clrolloverrevreqpk",
        "fcubswarningresp",
        "fcubserrorresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "ROLLOVER-REV-RES")
        protected List<ReverseRolloverFSResponce> rolloverrevres;
        @XmlElement(name = "CL-ROLLOVER-REV-REQ")
        protected List<ReverseRollover> clrolloverrevreq;
        @XmlElement(name = "CL-ROLLOVER-REV-REQ-IO")
        protected List<ReverseRollover> clrolloverrevreqio;
        @XmlElement(name = "CL-ROLLOVER-REV-REQ-PK")
        protected List<ReverseRolloverPK> clrolloverrevreqpk;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;

        /**
         * Gets the value of the rolloverrevres property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the rolloverrevres property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getROLLOVERREVRES().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReverseRolloverFSResponce }
         * 
         * 
         * @return
         *     The value of the rolloverrevres property.
         */
        public List<ReverseRolloverFSResponce> getROLLOVERREVRES() {
            if (rolloverrevres == null) {
                rolloverrevres = new ArrayList<>();
            }
            return this.rolloverrevres;
        }

        /**
         * Gets the value of the clrolloverrevreq property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrolloverrevreq property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERREVREQ().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReverseRollover }
         * 
         * 
         * @return
         *     The value of the clrolloverrevreq property.
         */
        public List<ReverseRollover> getCLROLLOVERREVREQ() {
            if (clrolloverrevreq == null) {
                clrolloverrevreq = new ArrayList<>();
            }
            return this.clrolloverrevreq;
        }

        /**
         * Gets the value of the clrolloverrevreqio property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrolloverrevreqio property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERREVREQIO().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReverseRollover }
         * 
         * 
         * @return
         *     The value of the clrolloverrevreqio property.
         */
        public List<ReverseRollover> getCLROLLOVERREVREQIO() {
            if (clrolloverrevreqio == null) {
                clrolloverrevreqio = new ArrayList<>();
            }
            return this.clrolloverrevreqio;
        }

        /**
         * Gets the value of the clrolloverrevreqpk property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clrolloverrevreqpk property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLROLLOVERREVREQPK().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ReverseRolloverPK }
         * 
         * 
         * @return
         *     The value of the clrolloverrevreqpk property.
         */
        public List<ReverseRolloverPK> getCLROLLOVERREVREQPK() {
            if (clrolloverrevreqpk == null) {
                clrolloverrevreqpk = new ArrayList<>();
            }
            return this.clrolloverrevreqpk;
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
