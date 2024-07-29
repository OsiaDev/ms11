package cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.utils;

import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.DefaultHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.bdg.dtos.RequestHeaderDTO;
import cl.bch.cloud.ms.prd.cdto.aviso.cobro.ws.FCUBSCLService.*;

import javax.xml.datatype.DatatypeConfigurationException;
import java.math.BigDecimal;
import java.text.ParseException;

public final class RequestReverseAccountCoreMapper {
	private static final String HEADER_OPERATION = "ReverseAccount";
	private static final String HEADER_ENTITY = "ENTITY_ID1";
	private static final String HEADER_MODULEID = "CL";

	private RequestReverseAccountCoreMapper() {
		throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
	}

	public static REVERSEACCOUNTFSFSREQ output(
			RequestHeaderDTO headers,
			String branchCode
	) throws DatatypeConfigurationException, ParseException {
		final REVERSEACCOUNTFSFSREQ output = new REVERSEACCOUNTFSFSREQ();
		output.setFCUBSBODY(mapBody(headers));
		output.setFCUBSHEADER(mapHeader(headers, branchCode));
		return output;
	}

	private static REVERSEACCOUNTFSFSREQ.FCUBSBODY mapBody(
			RequestHeaderDTO headers
	) {
		final REVERSEACCOUNTFSFSREQ.FCUBSBODY body = new REVERSEACCOUNTFSFSREQ.FCUBSBODY();
		AccountFullType typeBody = new AccountFullType();
		body.setAccountMasterFull(typeBody);
		typeBody.setVERSION(BigDecimal.ONE);
		typeBody.setTXNID(headers.getIdTransaccionNegocio().concat("REV"));
		typeBody.setTXNID(headers.getIdTransaccionNegocio());
		return body;
	}

	private static FCUBSHEADERType mapHeader(RequestHeaderDTO headers, String branchCode) {
		final FCUBSHEADERType typeHeader = new FCUBSHEADERType();
		DefaultHeaderDTO defaultHeaderDTO = new DefaultHeaderDTO();
		defaultHeaderDTO.setIdTransaccion(headers.getIdTransaccionNegocio());
		defaultHeaderDTO.setIdCanal(headers.getIdCanal());
		defaultHeaderDTO.setUser(headers.getUsuario());
		defaultHeaderDTO.setOperacion(HEADER_OPERATION);
		FCUBDefaultHeaders.setDefaultHeaders(
				typeHeader,
				defaultHeaderDTO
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
