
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
 *                   <element name="ALiqdSusp-Res" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveALiqdSuspPKResponse" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-Save-ALiqdSusp-Req" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveALiqdSuspFS" maxOccurs="unbounded" minOccurs="0"/>
 *                   <element name="CL-Save-ALiqdSusp-Req-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveALiqdSuspIO" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlRootElement(name = "SAVEALIQDSUSP_IOPK_RES")
public class SAVEALIQDSUSPIOPKRES {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected SAVEALIQDSUSPIOPKRES.FCUBSBODY fcubsbody;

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
     *     {@link SAVEALIQDSUSPIOPKRES.FCUBSBODY }
     *     
     */
    public SAVEALIQDSUSPIOPKRES.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link SAVEALIQDSUSPIOPKRES.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(SAVEALIQDSUSPIOPKRES.FCUBSBODY value) {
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
     *         <element name="ALiqdSusp-Res" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveALiqdSuspPKResponse" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-Save-ALiqdSusp-Req" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveALiqdSuspFS" maxOccurs="unbounded" minOccurs="0"/>
     *         <element name="CL-Save-ALiqdSusp-Req-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveALiqdSuspIO" maxOccurs="unbounded" minOccurs="0"/>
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
        "aLiqdSuspRes",
        "clSaveALiqdSuspReq",
        "clSaveALiqdSuspReqIO",
        "fcubswarningresp",
        "fcubserrorresp"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "ALiqdSusp-Res")
        protected List<SaveALiqdSuspPKResponse> aLiqdSuspRes;
        @XmlElement(name = "CL-Save-ALiqdSusp-Req")
        protected List<SaveALiqdSuspFS> clSaveALiqdSuspReq;
        @XmlElement(name = "CL-Save-ALiqdSusp-Req-IO")
        protected List<SaveALiqdSuspIO> clSaveALiqdSuspReqIO;
        @XmlElement(name = "FCUBS_WARNING_RESP")
        protected List<WARNINGType> fcubswarningresp;
        @XmlElement(name = "FCUBS_ERROR_RESP")
        protected List<ERRORType> fcubserrorresp;

        /**
         * Gets the value of the aLiqdSuspRes property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the aLiqdSuspRes property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getALiqdSuspRes().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveALiqdSuspPKResponse }
         * 
         * 
         * @return
         *     The value of the aLiqdSuspRes property.
         */
        public List<SaveALiqdSuspPKResponse> getALiqdSuspRes() {
            if (aLiqdSuspRes == null) {
                aLiqdSuspRes = new ArrayList<>();
            }
            return this.aLiqdSuspRes;
        }

        /**
         * Gets the value of the clSaveALiqdSuspReq property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clSaveALiqdSuspReq property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLSaveALiqdSuspReq().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveALiqdSuspFS }
         * 
         * 
         * @return
         *     The value of the clSaveALiqdSuspReq property.
         */
        public List<SaveALiqdSuspFS> getCLSaveALiqdSuspReq() {
            if (clSaveALiqdSuspReq == null) {
                clSaveALiqdSuspReq = new ArrayList<>();
            }
            return this.clSaveALiqdSuspReq;
        }

        /**
         * Gets the value of the clSaveALiqdSuspReqIO property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the Jakarta XML Binding object.
         * This is why there is not a {@code set} method for the clSaveALiqdSuspReqIO property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getCLSaveALiqdSuspReqIO().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link SaveALiqdSuspIO }
         * 
         * 
         * @return
         *     The value of the clSaveALiqdSuspReqIO property.
         */
        public List<SaveALiqdSuspIO> getCLSaveALiqdSuspReqIO() {
            if (clSaveALiqdSuspReqIO == null) {
                clSaveALiqdSuspReqIO = new ArrayList<>();
            }
            return this.clSaveALiqdSuspReqIO;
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
