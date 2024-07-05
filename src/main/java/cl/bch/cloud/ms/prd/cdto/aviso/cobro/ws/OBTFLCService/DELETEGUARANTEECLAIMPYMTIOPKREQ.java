
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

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
 *         <element name="FCUBS_HEADER" type="{http://fcubs.ofss.com/service/OBTFLCService}FCUBS_HEADERType"/>
 *         <element name="FCUBS_BODY">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="Guarantee-Claim-IO" type="{http://fcubs.ofss.com/service/OBTFLCService}GuaranteeClaimPymt-Delete-IO-Type"/>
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
@XmlRootElement(name = "DELETEGUARANTEECLAIMPYMT_IOPK_REQ")
public class DELETEGUARANTEECLAIMPYMTIOPKREQ {

    @XmlElement(name = "FCUBS_HEADER", required = true)
    protected FCUBSHEADERType fcubsheader;
    @XmlElement(name = "FCUBS_BODY", required = true)
    protected DELETEGUARANTEECLAIMPYMTIOPKREQ.FCUBSBODY fcubsbody;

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
     *     {@link DELETEGUARANTEECLAIMPYMTIOPKREQ.FCUBSBODY }
     *     
     */
    public DELETEGUARANTEECLAIMPYMTIOPKREQ.FCUBSBODY getFCUBSBODY() {
        return fcubsbody;
    }

    /**
     * Define el valor de la propiedad fcubsbody.
     * 
     * @param value
     *     allowed object is
     *     {@link DELETEGUARANTEECLAIMPYMTIOPKREQ.FCUBSBODY }
     *     
     */
    public void setFCUBSBODY(DELETEGUARANTEECLAIMPYMTIOPKREQ.FCUBSBODY value) {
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
     *         <element name="Guarantee-Claim-IO" type="{http://fcubs.ofss.com/service/OBTFLCService}GuaranteeClaimPymt-Delete-IO-Type"/>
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
        "guaranteeClaimIO"
    })
    public static class FCUBSBODY {

        @XmlElement(name = "Guarantee-Claim-IO", required = true)
        protected GuaranteeClaimPymtDeleteIOType guaranteeClaimIO;

        /**
         * Obtiene el valor de la propiedad guaranteeClaimIO.
         * 
         * @return
         *     possible object is
         *     {@link GuaranteeClaimPymtDeleteIOType }
         *     
         */
        public GuaranteeClaimPymtDeleteIOType getGuaranteeClaimIO() {
            return guaranteeClaimIO;
        }

        /**
         * Define el valor de la propiedad guaranteeClaimIO.
         * 
         * @param value
         *     allowed object is
         *     {@link GuaranteeClaimPymtDeleteIOType }
         *     
         */
        public void setGuaranteeClaimIO(GuaranteeClaimPymtDeleteIOType value) {
            this.guaranteeClaimIO = value;
        }

    }

}
