package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.mappers;


import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.IngresoAvisoCobroBGRequestDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;
import lombok.NoArgsConstructor;

import javax.xml.datatype.DatatypeConfigurationException;
import java.math.BigDecimal;
import java.text.ParseException;

@NoArgsConstructor
public class RequestReverseAccountCoreMapper {
	private static final String HEADER_OPERATION = "ReverseAccount";
	private static final String HEADER_ENTITY = "ENTITY_ID1";
	private static final String HEADER_MODULEID = "CL";

	public static REVERSEACCOUNTFSFSREQ output(
			IngresoAvisoCobroBGRequestDTO request,
			RequestHeaderDTO headers,
			String branchCode
	) throws DatatypeConfigurationException, ParseException {
		final REVERSEACCOUNTFSFSREQ output = new REVERSEACCOUNTFSFSREQ();
		output.setFCUBSBODY(mapBody(request, headers));
		output.setFCUBSHEADER(mapHeader(headers, branchCode));
		return output;
	}

	private static REVERSEACCOUNTFSFSREQ.FCUBSBODY mapBody(
			IngresoAvisoCobroBGRequestDTO request,
			RequestHeaderDTO headers
	) {
		final REVERSEACCOUNTFSFSREQ.FCUBSBODY body = new REVERSEACCOUNTFSFSREQ.FCUBSBODY();
		AccountFullType typeBody = new AccountFullType();
		body.setAccountMasterFull(typeBody);
		typeBody.setVERSION(new BigDecimal("1"));
		typeBody.setTXNID(headers.getIdTransaccionNegocio().concat("REV"));
		typeBody.setTXNID(headers.getIdTransaccionNegocio());
		return body;
	}

	private static FCUBSHEADERType mapHeader(RequestHeaderDTO headers, String branchCode) {
		final FCUBSHEADERType typeHeader = new FCUBSHEADERType();
		FCUBDefaultHeaders.setDefaultHeaders(
				typeHeader,
				headers.getIdCanal(),
				headers.getIdTransaccionNegocio(),
				HEADER_OPERATION,
				headers.getUsuario()
		);
		typeHeader.setMSGID(headers.getIdTransaccionNegocio().concat("REV"));
		typeHeader.setCORRELID(headers.getIdTransaccionNegocio().concat("REV"));
		typeHeader.setENTITY(HEADER_ENTITY);
		typeHeader.setBRANCH(branchCode);
		typeHeader.setMODULEID(HEADER_MODULEID);
		final FCUBSHEADERType.ADDL.PARAM param = new FCUBSHEADERType.ADDL.PARAM();
		final FCUBSHEADERType.ADDL addl = new FCUBSHEADERType.ADDL();
		param.setNAME("SMS_ID");
		param.setVALUE(headers.getUsuario());
		addl.getPARAM().add(param);
		typeHeader.setADDL(addl);
		return typeHeader;
	}
}
