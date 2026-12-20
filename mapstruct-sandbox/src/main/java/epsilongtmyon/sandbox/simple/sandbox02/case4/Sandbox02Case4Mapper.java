package epsilongtmyon.sandbox.simple.sandbox02.case4;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import epsilongtmyon.sandbox.simple.sandbox02.case4.dto.Sandbox02Case4FromDto;
import epsilongtmyon.sandbox.simple.sandbox02.case4.dto.Sandbox02Case4ToDto;

@Mapper(uses = { Sandbox02Case4Converter.class })
public interface Sandbox02Case4Mapper {
	Sandbox02Case4Mapper INSTANCE = Mappers.getMapper(Sandbox02Case4Mapper.class);

	// 個別でマッピング指定
	// アノテーションでもできるが、qualifiedByNameを使うと文字列でもできる。
	@Mapping(target="dateValue01", qualifiedByName = {Sandbox02Case4Converter.FORMAT_YYYYMMDD})
	@Mapping(target="dateValue02", qualifiedByName = {Sandbox02Case4Converter.FORMAT_YYYYMMDD_HYPHEN})
	Sandbox02Case4ToDto fromTo(Sandbox02Case4FromDto from);
}
