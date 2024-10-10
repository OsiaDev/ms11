package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.controllers;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGResponseDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services.AvisoCobroBGCreditoService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.xml.datatype.DatatypeConfigurationException;
import java.text.ParseException;

@RestController
@RequestMapping("/productos/creditos")
public class AvisoCobroBGCreditoController {
    private static final Logger LOGGER = LoggerFactory.getLogger(AvisoCobroBGCreditoController.class);
    private final static String HEADER = "header";

    final private AvisoCobroBGCreditoService service;

    public AvisoCobroBGCreditoController(AvisoCobroBGCreditoService service) {
        this.service = service;
    }

    @ApiImplicitParams({
            @ApiImplicitParam(name = "usuario", value = "Usuario", required = true, paramType = HEADER, dataTypeClass = String.class),
            @ApiImplicitParam(name = "pathService", value = "Path del Servicio", required = true, paramType = HEADER, dataTypeClass = String.class),
            @ApiImplicitParam(name = "idTransaccionNegocio", value = "ID de Transacción de Negocio", required = true, paramType = HEADER, dataTypeClass = String.class),
            @ApiImplicitParam(name = "internalCode", value = "Código Interno", required = false, paramType = HEADER, dataTypeClass = String.class),
            @ApiImplicitParam(name = "fechaHora", value = "Fecha y Hora", required = true, paramType = HEADER, dataTypeClass = String.class),
            @ApiImplicitParam(name = "idCanal", value = "ID del Canal", required = true, paramType = HEADER, dataTypeClass = String.class),
            @ApiImplicitParam(name = "numeroSucursal", value = "Número de Sucursal", required = false, paramType = HEADER, dataTypeClass = String.class),
            @ApiImplicitParam(name = "prioridad", value = "Prioridad", required = false, paramType = HEADER, dataTypeClass = String.class)
    })
    @SuppressWarnings("PMD.UseObjectForClearerAPI")
    @ApiOperation("Retorna la consulta de un aviso de transaccion")
    @PostMapping("/aviso/cobro-bdg")
    public IngresoAvisoCobroBGResponseDTO consultaAvisoCobroBGCredito(
            @RequestHeader(value = "usuario") String usuario,
            @RequestHeader(value = "pathServices") String pathService,
            @RequestHeader(value = "idTransaccionNegocio") String idTransaccionNegocio,
            @RequestHeader(value = "internalCode", required = false) String internalCode,
            @RequestHeader(value = "fechaHora") String fechaHora,
            @RequestHeader(value = "idCanal") String idCanal,
            @RequestHeader(value = "numeroSucursal", required = false) String numeroSucursal,
            @RequestHeader(value = "prioridad", required = false) String prioridad,
            @Valid @RequestBody IngresoAvisoCobroBGRequestDTO request)
            throws DatatypeConfigurationException, ParseException {
        RequestHeaderDTO headers = RequestHeaderDTO.builder()
                .usuario(usuario)
                .pathService(pathService)
                .idTransaccionNegocio(idTransaccionNegocio)
                .internalCode(internalCode)
                .fechaHora(fechaHora)
                .idCanal(idCanal)
                .numeroSucursal(numeroSucursal)
                .prioridad(prioridad)
                .build();
        LOGGER.info("HEADERS REQUEST ===> [{}]", headers.toString());

        return this.service.consultarAvisoCobroBGCredito(request, headers);
    }
}
