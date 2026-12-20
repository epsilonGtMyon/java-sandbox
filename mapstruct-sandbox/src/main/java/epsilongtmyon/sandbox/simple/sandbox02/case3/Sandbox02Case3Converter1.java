package epsilongtmyon.sandbox.simple.sandbox02.case3;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Sandbox02Case3Converter1 {

	private static final DateTimeFormatter formater = DateTimeFormatter.ofPattern("uuuu/MM/dd HH:mm:ss");

	public Timestamp strToTimestamp(String value) {
		if (value == null || value.isEmpty()) {
			return null;
		}

		LocalDateTime localDateTime = LocalDateTime.parse(value, formater);
		return Timestamp.valueOf(localDateTime);
	}
}
