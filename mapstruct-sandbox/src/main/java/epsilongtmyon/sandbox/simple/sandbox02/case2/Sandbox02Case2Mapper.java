package epsilongtmyon.sandbox.simple.sandbox02.case2;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import epsilongtmyon.sandbox.simple.sandbox02.case2.dto.Sandbox02Case2Response;
import epsilongtmyon.sandbox.simple.sandbox02.case2.dto.Sandbox02Case2Result;

@Mapper
public interface Sandbox02Case2Mapper {

	Sandbox02Case2Mapper INSTANCE = Mappers.getMapper(Sandbox02Case2Mapper.class);

	Sandbox02Case2Response resultToResponse(Sandbox02Case2Result result);

	// フォーマット指定
	@Mapping(target = "utilDateValue", dateFormat = "yyyy/MM/dd HH:mm:ss")
	@Mapping(target = "localDateValue", dateFormat = "uuuu/MM/dd")
	@Mapping(target = "localDateTimeValue", dateFormat = "uuuu/MM/dd HH:mm:ss")
	Sandbox02Case2Response resultToResponseWithFormat(Sandbox02Case2Result result);
}
