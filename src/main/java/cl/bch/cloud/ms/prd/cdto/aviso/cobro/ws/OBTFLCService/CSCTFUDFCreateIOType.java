
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para CSCTFUDF-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="CSCTFUDF-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTREFNO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="LATVERNO" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/>
 *         <element name="Txn-Fld-Details" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="FLDVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   <element name="FLDVALDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "CSCTFUDF-Create-IO-Type", propOrder = {
    "contrefno",
    "latverno",
    "txnFldDetails"
})
public class CSCTFUDFCreateIOType {

    @XmlElement(name = "CONTREFNO")
    protected String contrefno;
    @XmlElement(name = "LATVERNO")
    protected BigDecimal latverno;
    @XmlElement(name = "Txn-Fld-Details")
    protected List<CSCTFUDFCreateIOType.TxnFldDetails> txnFldDetails;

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
     * Obtiene el valor de la propiedad latverno.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getLATVERNO() {
        return latverno;
    }

    /**
     * Define el valor de la propiedad latverno.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setLATVERNO(BigDecimal value) {
        this.latverno = value;
    }

    /**
     * Gets the value of the txnFldDetails property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the txnFldDetails property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTxnFldDetails().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CSCTFUDFCreateIOType.TxnFldDetails }
     * 
     * 
     * @return
     *     The value of the txnFldDetails property.
     */
    public List<CSCTFUDFCreateIOType.TxnFldDetails> getTxnFldDetails() {
        if (txnFldDetails == null) {
            txnFldDetails = new ArrayList<>();
        }
        return this.txnFldDetails;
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
     *         <element name="FLDVAL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         <element name="FLDVALDESC" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "fldval",
        "fldvaldesc"
    })
    public static class TxnFldDetails {

        @XmlElement(name = "FLDVAL")
        protected String fldval;
        @XmlElement(name = "FLDVALDESC")
        protected String fldvaldesc;

        /**
         * Obtiene el valor de la propiedad fldval.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDVAL() {
            return fldval;
        }

        /**
         * Define el valor de la propiedad fldval.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDVAL(String value) {
            this.fldval = value;
        }

        /**
         * Obtiene el valor de la propiedad fldvaldesc.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFLDVALDESC() {
            return fldvaldesc;
        }

        /**
         * Define el valor de la propiedad fldvaldesc.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFLDVALDESC(String value) {
            this.fldvaldesc = value;
        }

    }

}
