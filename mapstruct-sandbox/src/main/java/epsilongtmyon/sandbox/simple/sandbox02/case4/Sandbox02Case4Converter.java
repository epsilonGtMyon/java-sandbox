package epsilongtmyon.sandbox.simple.sandbox02.case4;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.mapstruct.Named;

// @Namedはクラスにもつけることができる。ドキュメントだとクラスにもつけてる。
// ただそうすると formatDefault の指定がうまくいかない

public class Sandbox02Case4Converter {
	public static final String FORMAT_YYYYMMDD = "formatDateYYYYMMDD";
	public static final String FORMAT_YYYYMMDD_HYPHEN = "formatDateYYYYMMDDHyphen";

	// 何もないときはこれが使われてるみたい
	public String formatDefault(Date date) {
		return format(date, "yyyy/MM/dd HH:mms::s");
	}

	@Named(FORMAT_YYYYMMDD)
	public String formatDateYYYYMMDD(Date date) {
		return format(date, "yyyy/MM/dd");
	}

	@Named(FORMAT_YYYYMMDD_HYPHEN)
	public String formatDateYYYYMMDDHyphen(Date date) {
		return format(date, "yyyy-MM-dd");
	}

	private static String format(Date date, String format) {
		if (date == null) {
			return null;
		}

		return new SimpleDateFormat(format).format(date);
	}
}
