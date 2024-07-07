
package cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Cscdoctr-Full-Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="Cscdoctr-Full-Type">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="KEY_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="FUNCTION_ID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="Doc-Upload" maxOccurs="unbounded" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 <sequence>
 *                   <element name="DCREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="DOC_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="DOC_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 </sequence>
 *               </restriction>
 *             </complexContent>
 *           </complexType>
 *         </element>
 *         <element name="Ui-Columns" minOccurs="0">
 *           <complexType>
 *             <complexContent>
 *               <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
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
@XmlType(name = "Cscdoctr-Full-Type", propOrder = {
    "keyid",
    "functionid",
    "docUpload",
    "uiColumns"
})
public class CscdoctrFullType {

    @XmlElement(name = "KEY_ID")
    protected String keyid;
    @XmlElement(name = "FUNCTION_ID")
    protected String functionid;
    @XmlElement(name = "Doc-Upload")
    protected List<CscdoctrFullType.DocUpload> docUpload;
    @XmlElement(name = "Ui-Columns")
    protected CscdoctrFullType.UiColumns uiColumns;

    /**
     * Obtiene el valor de la propiedad keyid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getKEYID() {
        return keyid;
    }

    /**
     * Define el valor de la propiedad keyid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setKEYID(String value) {
        this.keyid = value;
    }

    /**
     * Obtiene el valor de la propiedad functionid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFUNCTIONID() {
        return functionid;
    }

    /**
     * Define el valor de la propiedad functionid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFUNCTIONID(String value) {
        this.functionid = value;
    }

    /**
     * Gets the value of the docUpload property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the docUpload property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDocUpload().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CscdoctrFullType.DocUpload }
     * 
     * 
     * @return
     *     The value of the docUpload property.
     */
    public List<CscdoctrFullType.DocUpload> getDocUpload() {
        if (docUpload == null) {
            docUpload = new ArrayList<>();
        }
        return this.docUpload;
    }

    /**
     * Obtiene el valor de la propiedad uiColumns.
     * 
     * @return
     *     possible object is
     *     {@link CscdoctrFullType.UiColumns }
     *     
     */
    public CscdoctrFullType.UiColumns getUiColumns() {
        return uiColumns;
    }

    /**
     * Define el valor de la propiedad uiColumns.
     * 
     * @param value
     *     allowed object is
     *     {@link CscdoctrFullType.UiColumns }
     *     
     */
    public void setUiColumns(CscdoctrFullType.UiColumns value) {
        this.uiColumns = value;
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
     *         <element name="DCREFNO" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="DOC_CATEGORY" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="DOC_TYPE" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         <element name="REMARKS" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "dcrefno",
        "doccategory",
        "doctype",
        "remarks"
    })
    public static class DocUpload {

        @XmlElement(name = "DCREFNO", required = true)
        protected String dcrefno;
        @XmlElement(name = "DOC_CATEGORY", required = true)
        protected String doccategory;
        @XmlElement(name = "DOC_TYPE", required = true)
        protected String doctype;
        @XmlElement(name = "REMARKS")
        protected String remarks;

        /**
         * Obtiene el valor de la propiedad dcrefno.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDCREFNO() {
            return dcrefno;
        }

        /**
         * Define el valor de la propiedad dcrefno.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDCREFNO(String value) {
            this.dcrefno = value;
        }

        /**
         * Obtiene el valor de la propiedad doccategory.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCCATEGORY() {
            return doccategory;
        }

        /**
         * Define el valor de la propiedad doccategory.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCCATEGORY(String value) {
            this.doccategory = value;
        }

        /**
         * Obtiene el valor de la propiedad doctype.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDOCTYPE() {
            return doctype;
        }

        /**
         * Define el valor de la propiedad doctype.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDOCTYPE(String value) {
            this.doctype = value;
        }

        /**
         * Obtiene el valor de la propiedad remarks.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getREMARKS() {
            return remarks;
        }

        /**
         * Define el valor de la propiedad remarks.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setREMARKS(String value) {
            this.remarks = value;
        }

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
    public static class UiColumns {


    }

}
