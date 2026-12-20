package epsilongtmyon.sandbox.simple.sandbox02.case3;

import java.time.format.DateTimeFormatter;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import epsilongtmyon.sandbox.simple.sandbox02.case3.dto.Sandbox02Case3FromDto;
import epsilongtmyon.sandbox.simple.sandbox02.case3.dto.Sandbox02Case3ToDto;

// uses に指定先のクラスに 変換用のメソッドが定義されていればそれを使う
@Mapper(uses = { Sandbox02Case3Converter1.class })
public interface Sandbox02Case3Mapper2 {

	DateTimeFormatter formater = DateTimeFormatter.ofPattern("uuuu/MM/dd HH:mm:ss");

	Sandbox02Case3Mapper2 INSTANCE = Mappers.getMapper(Sandbox02Case3Mapper2.class);

	Sandbox02Case3ToDto fromTo(Sandbox02Case3FromDto from);

}
