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
    @NotNull(message = "el parametro numeroCredito no puede ser nulo")
    private String numeroCredito;

    @XmlElement(name = "fechaOperacion")
    @NotNull(message = "el parametro fechaOperacion no puede ser nulo")
    private String fechaOperacion;

    @XmlElement(name = "sucursalOperacion")
    @NotNull(message = "el parametro sucursalOperacion no puede ser nulo")
    private String sucursalOperacion;

    @XmlElement(name = "fechaVencimientoOriginal")
    @NotNull(message = "el parametro fechaVencimientoOriginal no puede ser nulo")
    private String fechaVencimientoOriginal;

    @XmlElement(name = "fechaVencimientoNueva")
    @NotNull(message = "el parametro fechaVencimientoNueva no puede ser nulo")
    private String fechaVencimientoNueva;

    @XmlElement(name = "fechaPrimerVencimientoNueva")
    @NotNull(message = "el parametro fechaPrimerVencimientoNueva no puede ser nulo")
    private String fechaPrimerVencimientoNueva;

    @XmlElement(name = "valorTasa")
    @NotNull(message = "el parametro valorTasa no puede ser nulo")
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
    @NotNull(message = "el parametro componenteCuotas no puede ser nulo")
    private ComponenteCuotasDTO componenteCuotas;
}
