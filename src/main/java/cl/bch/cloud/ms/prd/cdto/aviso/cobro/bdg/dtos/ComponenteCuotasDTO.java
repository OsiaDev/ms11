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
    @NotNull(message = "el parametro numeroCuotas no puede ser nulo")
    private String numeroCuotas;

    @XmlElement(name = "frecuencia")
    @NotNull(message = "el parametro frecuencia no puede ser nulo")
    private String frecuencia;

    @XmlElement(name = "periodicidad")
    @NotNull(message = "el parametro periodicidad no puede ser nulo")
    private String periodicidad;
}
