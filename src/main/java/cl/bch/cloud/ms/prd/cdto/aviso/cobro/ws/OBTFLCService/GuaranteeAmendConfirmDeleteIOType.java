
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para GuaranteeAmendConfirm-Delete-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="GuaranteeAmendConfirm-Delete-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="NO_OF_AMND" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Document-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "GuaranteeAmendConfirm-Delete-IO-Type", propOrder = {
    "contrefno",
    "noofamnd",
    "documentDetails"
})
public class GuaranteeAmendConfirmDeleteIOType {

    @XmlElement(name = "CONTREFNO", required = true)
    protected String contrefno;
    @XmlElement(name = "NO_OF_AMND")
    protected BigDecimal noofamnd;
    @XmlElement(name = "Document-Details")
    protected List<GuaranteeAmendConfirmDeleteIOType.DocumentDetails> documentDetails;

    /**
     * Obtiene el valor de la propiedad contrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTREFNO() {
        return contrefno;
    }

    /**
     * Define el valor de la propiedad contrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTREFNO(String value) {
        this.contrefno = value;
    }

    /**
     * Obtiene el valor de la propiedad noofamnd.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getNOOFAMND() {
        return noofamnd;
    }

    /**
     * Define el valor de la propiedad noofamnd.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setNOOFAMND(BigDecimal value) {
        this.noofamnd = value;
    }

    /**
     * Gets the value of the documentDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the documentDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDocumentDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link GuaranteeAmendConfirmDeleteIOType.DocumentDetails }
     * 
     * 
     * @return
     *     The value of the documentDetails property.
     */
    public List<GuaranteeAmendConfirmDeleteIOType.DocumentDetails> getDocumentDetails() {
        if (documentDetails == null) {
            documentDetails = new ArrayList<>();
        }
        return this.documentDetails;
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
     *         <element name="DOCORIGINAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "docoriginal"
    })
    public static class DocumentDetails {

        @XmlElement(name = "DOCORIGINAL")
        protected String docoriginal;

        /**
         * Obtiene el valor de la propiedad docoriginal.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCORIGINAL() {
            return docoriginal;
        }

        /**
         * Define el valor de la propiedad docoriginal.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCORIGINAL(String value) {
            this.docoriginal = value;
        }

    }

}
