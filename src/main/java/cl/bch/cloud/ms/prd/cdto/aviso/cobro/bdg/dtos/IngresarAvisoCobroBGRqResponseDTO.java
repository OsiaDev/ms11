package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class IngresarAvisoCobroBGRqResponseDTO {
    private RetornoDTO retorno;
    private DetalleDTO detalle;
    private CreditoDTO credito;
    private ComponenteCuotasDTO componenteCuotas;
    private ListaAdvertenciasDTO listaAdvertencias;
}
