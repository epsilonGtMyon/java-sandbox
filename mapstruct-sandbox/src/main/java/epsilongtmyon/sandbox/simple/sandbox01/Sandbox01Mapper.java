package epsilongtmyon.sandbox.simple.sandbox01;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import epsilongtmyon.sandbox.simple.sandbox01.dto.Sandbox01DtoA;
import epsilongtmyon.sandbox.simple.sandbox01.dto.Sandbox01DtoB;

@Mapper
public interface Sandbox01Mapper {

	public static final Sandbox01Mapper INSTANCE = Mappers.getMapper(Sandbox01Mapper.class);

	/**
	 * 同じオブジェクト
	 * @param dtoA
	 * @return
	 */
	Sandbox01DtoA mapAtoA(Sandbox01DtoA dtoA);

	/**
	 * 型変換
	 * 
	 * @param dtoA
	 * @return
	 */
	// target側のプロパティがコピー元にない場合は警告がでるので
	@Mapping(target = "onlyBValue01", ignore = true)
	Sandbox01DtoB mapAtoB(Sandbox01DtoA dtoA);

	//-------------------------

	/**
	 * 個別マッピング
	 * @param dtoA
	 * @return
	 */
	@Mapping(source = "onlyAValue01", target = "onlyBValue01")
	Sandbox01DtoB mapAtoBWithOnlyA(Sandbox01DtoA dtoA);
}
