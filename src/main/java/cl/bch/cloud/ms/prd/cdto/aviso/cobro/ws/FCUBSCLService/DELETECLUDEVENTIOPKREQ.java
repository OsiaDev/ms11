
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
 *                   <element name="Cl-Delete-Udevent-Req-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}DeleteUdeventRequestPK"/>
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
@XmlRootElement(name = "DELETECLUDEVENT_IOPK_REQ")
public class DELETECLUDEVENTIOPKREQ {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected DELETECLUDEVENTIOPKREQ.FCUBSBODY fcubsbody;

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
     *     {@link DELETECLUDEVENTIOPKREQ.FCUBSBODY }
     *     
     */
    public DELETECLUDEVENTIOPKREQ.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link DELETECLUDEVENTIOPKREQ.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(DELETECLUDEVENTIOPKREQ.FCUBSBODY value) {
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
     *         <element name="Cl-Delete-Udevent-Req-PK" type="{http://fcubs.ofss.com/service/FCUBSCLService}DeleteUdeventRequestPK"/>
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
        "clDeleteUdeventReqPK"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Cl-Delete-Udevent-Req-PK", required = true)
        protected DeleteUdeventRequestPK clDeleteUdeventReqPK;

        /**
         * Obtiene el valor de la propiedad clDeleteUdeventReqPK.
         * 
         * @return
         *     possible object is
         *     {@link DeleteUdeventRequestPK }
         *     
         */
        public DeleteUdeventRequestPK getClDeleteUdeventReqPK() {
            return clDeleteUdeventReqPK;
        }

        /**
         * Define el valor de la propiedad clDeleteUdeventReqPK.
         * 
         * @param value
         *     allowed object is
         *     {@link DeleteUdeventRequestPK }
         *     
         */
        public void setClDeleteUdeventReqPK(DeleteUdeventRequestPK value) {
            this.clDeleteUdeventReqPK = value;
        }

    }

}
