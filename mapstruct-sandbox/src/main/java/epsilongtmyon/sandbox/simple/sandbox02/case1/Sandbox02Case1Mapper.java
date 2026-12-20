package epsilongtmyon.sandbox.simple.sandbox02.case1;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import epsilongtmyon.sandbox.simple.sandbox02.case1.dto.Sandbox02Case1Param;
import epsilongtmyon.sandbox.simple.sandbox02.case1.dto.Sandbox02Case1Request;

@Mapper
public interface Sandbox02Case1Mapper {

	Sandbox02Case1Mapper INSTANCE = Mappers.getMapper(Sandbox02Case1Mapper.class);


	Sandbox02Case1Param requestToParamCase1(Sandbox02Case1Request request);

	// フォーマット指定
	@Mapping(target = "utilDateValue", dateFormat = "yyyy/MM/dd HH:mm:ss")
	@Mapping(target = "localDateValue", dateFormat = "uuuu/MM/dd")
	Sandbox02Case1Param requestToParamCase1WithFormat(Sandbox02Case1Request request);

}
