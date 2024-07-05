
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
 *                   <element name="Account-Master-Details-PK-Res" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveAccountPKResponse" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-Save-AccSim-Req" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveAccount" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-Save-AccSim-Req-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveAccountIO" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlRootElement(name = "SAVEACCSIM_IOPK_RES")
public class SAVEACCSIMIOPKRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected SAVEACCSIMIOPKRES.FCUBSBODY fcubsbody;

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
     *     {@link SAVEACCSIMIOPKRES.FCUBSBODY }
     *     
     */
    public SAVEACCSIMIOPKRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link SAVEACCSIMIOPKRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(SAVEACCSIMIOPKRES.FCUBSBODY value) {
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
     *         <element name="Account-Master-Details-PK-Res" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveAccountPKResponse" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-Save-AccSim-Req" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveAccount" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-Save-AccSim-Req-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveAccountIO" maxOccurs="unbounded" minOccurs="0"/>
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
        "accountMasterDetailsPKRes",
        "clSaveAccSimReq",
        "clSaveAccSimReqIO",
        "fcubswarningresp",
        "fcubserrorresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Account-Master-Details-PK-Res")
        protected List<SaveAccountPKResponse> accountMasterDetailsPKRes;
        @XmlElement(name = "CL-Save-AccSim-Req")
        protected List<SaveAccount> clSaveAccSimReq;
        @XmlElement(name = "CL-Save-AccSim-Req-IO")
        protected List<SaveAccountIO> clSaveAccSimReqIO;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;

        /**
         * Gets the value of the accountMasterDetailsPKRes property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the accountMasterDetailsPKRes property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAccountMasterDetailsPKRes().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveAccountPKResponse }
         * 
         * 
         * @return
         *     The value of the accountMasterDetailsPKRes property.
         */
        public List<SaveAccountPKResponse> getAccountMasterDetailsPKRes() {
            if (accountMasterDetailsPKRes == null) {
                accountMasterDetailsPKRes = new ArrayList<>();
            }
            return this.accountMasterDetailsPKRes;
        }

        /**
         * Gets the value of the clSaveAccSimReq property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clSaveAccSimReq property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLSaveAccSimReq().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveAccount }
         * 
         * 
         * @return
         *     The value of the clSaveAccSimReq property.
         */
        public List<SaveAccount> getCLSaveAccSimReq() {
            if (clSaveAccSimReq == null) {
                clSaveAccSimReq = new ArrayList<>();
            }
            return this.clSaveAccSimReq;
        }

        /**
         * Gets the value of the clSaveAccSimReqIO property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clSaveAccSimReqIO property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLSaveAccSimReqIO().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveAccountIO }
         * 
         * 
         * @return
         *     The value of the clSaveAccSimReqIO property.
         */
        public List<SaveAccountIO> getCLSaveAccSimReqIO() {
            if (clSaveAccSimReqIO == null) {
                clSaveAccSimReqIO = new ArrayList<>();
            }
            return this.clSaveAccSimReqIO;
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
