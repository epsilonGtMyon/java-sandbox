package epsilongtmyon.sandbox.simple.sandbox02.case3;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import epsilongtmyon.sandbox.simple.sandbox02.case3.dto.Sandbox02Case3FromDto;
import epsilongtmyon.sandbox.simple.sandbox02.case3.dto.Sandbox02Case3ToDto;

@Mapper
public interface Sandbox02Case3Mapper1 {

	DateTimeFormatter formater = DateTimeFormatter.ofPattern("uuuu/MM/dd HH:mm:ss");

	Sandbox02Case3Mapper1 INSTANCE = Mappers.getMapper(Sandbox02Case3Mapper1.class);

	// strToTimestamp はTimestampの親クラスのDateでも使われている。
	Sandbox02Case3ToDto fromTo(Sandbox02Case3FromDto from);

	// StringからTimestampを作る方法がないのでここで定義する
	// そうすると自動的に使われる。
	default Timestamp strToTimestamp(String value) {
		if (value == null || value.isEmpty()) {
			return null;
		}

		LocalDateTime localDateTime = LocalDateTime.parse(value, formater);
		return Timestamp.valueOf(localDateTime);
	}
}
