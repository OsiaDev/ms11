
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
 *         <element name="FCUBS_HEADER" type="{http://fcubs.ofss.com/service/FCUBSCLService}FCUBS_HEADERType"/>
 *         <element name="FCUBS_BODY">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="CL-Save-ALiqdSusp-Req-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveALiqdSuspIO"/>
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
@XmlRootElement(name = "SAVEALIQDSUSP_IOPK_REQ")
public class SAVEALIQDSUSPIOPKREQ {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected SAVEALIQDSUSPIOPKREQ.FCUBSBODY fcubsbody;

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
     *     {@link SAVEALIQDSUSPIOPKREQ.FCUBSBODY }
     *     
     */
    public SAVEALIQDSUSPIOPKREQ.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link SAVEALIQDSUSPIOPKREQ.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(SAVEALIQDSUSPIOPKREQ.FCUBSBODY value) {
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
     *         <element name="CL-Save-ALiqdSusp-Req-IO" type="{http://fcubs.ofss.com/service/FCUBSCLService}SaveALiqdSuspIO"/>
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
        "clSaveALiqdSuspReqIO"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "CL-Save-ALiqdSusp-Req-IO", required = true)
        protected SaveALiqdSuspIO clSaveALiqdSuspReqIO;

        /**
         * Obtiene el valor de la propiedad clSaveALiqdSuspReqIO.
         * 
         * @return
         *     possible object is
         *     {@link SaveALiqdSuspIO }
         *     
         */
        public SaveALiqdSuspIO getCLSaveALiqdSuspReqIO() {
            return clSaveALiqdSuspReqIO;
        }

        /**
         * Define el valor de la propiedad clSaveALiqdSuspReqIO.
         * 
         * @param value
         *     allowed object is
         *     {@link SaveALiqdSuspIO }
         *     
         */
        public void setCLSaveALiqdSuspReqIO(SaveALiqdSuspIO value) {
            this.clSaveALiqdSuspReqIO = value;
        }

    }

}
