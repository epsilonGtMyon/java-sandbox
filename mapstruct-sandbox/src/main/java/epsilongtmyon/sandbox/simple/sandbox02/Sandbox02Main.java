package epsilongtmyon.sandbox.simple.sandbox02;

import epsilongtmyon.sandbox.simple.sandbox02.dto.case1.Sandbox02Case1Param;
import epsilongtmyon.sandbox.simple.sandbox02.dto.case1.Sandbox02Case1Request;

public class Sandbox02Main {

	public static void main(String[] args) {

		Sandbox02Main main = new Sandbox02Main();

		main.start1();
		main.start2();
	}

	private void start1() {
		Sandbox02Case1Request req = new Sandbox02Case1Request();
		req.setTextValue("aaaa");
		req.setIntValue("234");
		req.setBigDecimalValue("45000.123");
		req.setUtilDateValue("2025/01/01 11:22:33");
		req.setLocalDateValue("2025-01-01"); //LocalDate.parseが使われる。

		Sandbox02Case1Param param = Sandbox02Mapper.INSTANCE.requestToParamCase1(req);
		System.out.println(param);
	}

	private void start2() {
		Sandbox02Case1Request req = new Sandbox02Case1Request();
		req.setTextValue("aaaa");
		req.setIntValue("234");
		req.setBigDecimalValue("45000.123");
		req.setUtilDateValue("2025/01/01 11:22:33");
		req.setLocalDateValue("2025/01/01");

		// 日付にフォーマット指定あり
		Sandbox02Case1Param param = Sandbox02Mapper.INSTANCE.requestToParamCase1WithFormat(req);
		System.out.println(param);
	}

}
