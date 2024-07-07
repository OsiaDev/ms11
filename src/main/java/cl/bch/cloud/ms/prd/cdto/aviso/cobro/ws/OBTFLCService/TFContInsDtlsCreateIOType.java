
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.OBTFLCService;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TFContInsDtls-Create-IO-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="TFContInsDtls-Create-IO-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="CONTRACT_REF_NO" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Standard-Ins" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Trans-Ins" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="INSTRUCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "TFContInsDtls-Create-IO-Type", propOrder = {
    "contractrefno",
    "standardIns",
    "transIns"
})
public class TFContInsDtlsCreateIOType {

    @XmlElement(name = "CONTRACT_REF_NO")
    protected String contractrefno;
    @XmlElement(name = "Standard-Ins")
    protected List<TFContInsDtlsCreateIOType.StandardIns> standardIns;
    @XmlElement(name = "Trans-Ins")
    protected TFContInsDtlsCreateIOType.TransIns transIns;

    /**
     * Obtiene el valor de la propiedad contractrefno.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCONTRACTREFNO() {
        return contractrefno;
    }

    /**
     * Define el valor de la propiedad contractrefno.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCONTRACTREFNO(String value) {
        this.contractrefno = value;
    }

    /**
     * Gets the value of the standardIns property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the standardIns property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getStandardIns().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TFContInsDtlsCreateIOType.StandardIns }
     * 
     * 
     * @return
     *     The value of the standardIns property.
     */
    public List<TFContInsDtlsCreateIOType.StandardIns> getStandardIns() {
        if (standardIns == null) {
            standardIns = new ArrayList<>();
        }
        return this.standardIns;
    }

    /**
     * Obtiene el valor de la propiedad transIns.
     * 
     * @return
     *     possible object is
     *     {@link TFContInsDtlsCreateIOType.TransIns }
     *     
     */
    public TFContInsDtlsCreateIOType.TransIns getTransIns() {
        return transIns;
    }

    /**
     * Define el valor de la propiedad transIns.
     * 
     * @param value
     *     allowed object is
     *     {@link TFContInsDtlsCreateIOType.TransIns }
     *     
     */
    public void setTransIns(TFContInsDtlsCreateIOType.TransIns value) {
        this.transIns = value;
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
     *     </restriction>
     *   </complexContent>
     * </complexType>
     * }</pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "")
    public static class StandardIns {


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
     *         <element name="INSTRUCTION" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "instruction"
    })
    public static class TransIns {

        @XmlElement(name = "INSTRUCTION")
        protected String instruction;

        /**
         * Obtiene el valor de la propiedad instruction.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getINSTRUCTION() {
            return instruction;
        }

        /**
         * Define el valor de la propiedad instruction.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setINSTRUCTION(String value) {
            this.instruction = value;
        }

    }

}
