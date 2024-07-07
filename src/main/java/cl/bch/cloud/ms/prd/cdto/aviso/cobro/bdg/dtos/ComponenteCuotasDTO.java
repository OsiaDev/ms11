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
public class ComponenteCuotasDTO {
    @XmlElement(name = "numeroCuotas")
    @NotNull
    private String numeroCuotas;

    @XmlElement(name = "frecuencia")
    @NotNull
    private String frecuencia;

    @XmlElement(name = "periodicidad")
    @NotNull
    private String periodicidad;
}
