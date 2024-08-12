package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class IngresarAvisoCobroBGRqRequestDTO {
    @NotNull(message = "el parametro boleta no puede ser null")
    @Valid
    private BoletaDTO boleta;
    @NotNull(message = "el parametro credito no puede ser null")
    @Valid
    private CreditoDTO credito;
}
