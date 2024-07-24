package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class CreditoDTO {
    @XmlElement(name = "numeroCredito")
    @NotNull
    private String numeroCredito;

    @XmlElement(name = "fechaOperacion")
    @NotNull
    private String fechaOperacion;

    @XmlElement(name = "sucursalOperacion")
    @NotNull
    private String sucursalOperacion;

    @XmlElement(name = "fechaVencimientoOriginal")
    @NotNull
    private String fechaVencimientoOriginal;

    @XmlElement(name = "fechaVencimientoNueva")
    @NotNull
    private String fechaVencimientoNueva;

    @XmlElement(name = "fechaPrimerVencimientoNueva")
    @NotNull
    private String fechaPrimerVencimientoNueva;

    @XmlElement(name = "valorTasa")
    @NotNull
    private String valorTasa;

    @XmlElement(name = "oficinaCuentaCorriente")
    private String oficinaCuentaCorriente;

    @XmlElement(name = "cuentaCorriente")
    private String cuentaCorriente;

    @XmlElement(name = "oficinaCuentaCorrienteML")
    private String oficinaCuentaCorrienteML;

    @XmlElement(name = "cuentaCorrienteML")
    private String cuentaCorrienteML;

    @XmlElement(name = "componenteCuotas")
    @NotNull
    private ComponenteCuotasDTO componenteCuotas;
}
