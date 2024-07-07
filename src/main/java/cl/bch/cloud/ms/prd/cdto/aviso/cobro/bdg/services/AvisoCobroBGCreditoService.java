package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.services;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGResponseDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;

import javax.xml.datatype.DatatypeConfigurationException;
import java.text.ParseException;

public interface AvisoCobroBGCreditoService {
    IngresoAvisoCobroBGResponseDTO consultarAvisoCobroBGCredito(
            IngresoAvisoCobroBGRequestDTO request,
            RequestHeaderDTO headers
    ) throws DatatypeConfigurationException, ParseException;
}
