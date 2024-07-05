package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class DetalleDTO {
    private String llaveDocumentoInterno;
    private String fechaAvisoCobro;
    private String montoSolicitudCobro;
    private String descripcionSolicitud;
    private String fechaContable;
    private String fechaVencimientoBG;
    private String nombreBeneficiario;
    private String estadoAutorizacion;
    private String sucursalEmision;
    private String estadoSolicitudCobro;
    private String fechaExpiracionCobro;
    private String fechaInicioCobro;
    private String numeroBG;
    private String estadoContable;
    private String fechaVencimientoExtendida;
}
