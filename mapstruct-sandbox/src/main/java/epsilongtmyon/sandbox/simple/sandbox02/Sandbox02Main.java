package epsilongtmyon.sandbox.simple.sandbox02;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import epsilongtmyon.sandbox.simple.sandbox02.case1.Sandbox02Case1Mapper;
import epsilongtmyon.sandbox.simple.sandbox02.case1.dto.Sandbox02Case1Param;
import epsilongtmyon.sandbox.simple.sandbox02.case1.dto.Sandbox02Case1Request;
import epsilongtmyon.sandbox.simple.sandbox02.case2.Sandbox02Case2Mapper;
import epsilongtmyon.sandbox.simple.sandbox02.case2.dto.Sandbox02Case2Response;
import epsilongtmyon.sandbox.simple.sandbox02.case2.dto.Sandbox02Case2Result;
import epsilongtmyon.sandbox.simple.sandbox02.case3.Sandbox02Case3Mapper1;
import epsilongtmyon.sandbox.simple.sandbox02.case3.Sandbox02Case3Mapper2;
import epsilongtmyon.sandbox.simple.sandbox02.case3.dto.Sandbox02Case3FromDto;
import epsilongtmyon.sandbox.simple.sandbox02.case3.dto.Sandbox02Case3ToDto;
import epsilongtmyon.sandbox.simple.sandbox02.case4.Sandbox02Case4Mapper;
import epsilongtmyon.sandbox.simple.sandbox02.case4.dto.Sandbox02Case4FromDto;
import epsilongtmyon.sandbox.simple.sandbox02.case4.dto.Sandbox02Case4ToDto;

public class Sandbox02Main {

	public static void main(String[] args) {

		Sandbox02Main main = new Sandbox02Main();

		main.case1Start1();
		main.case1Start2();
		
		main.case2Start1();
		main.case2Start2();
		
		main.case3Start1();
		
		main.case4Start1();
	}

	private void case1Start1() {
		Sandbox02Case1Request req = new Sandbox02Case1Request();
		req.setTextValue("aaaa");
		req.setIntValue("234");
		req.setBigDecimalValue("45000.123");
		req.setUtilDateValue("2025/01/01 11:22:33");
		req.setLocalDateValue("2025-01-01"); //LocalDate.parseが使われる。

		Sandbox02Case1Param param = Sandbox02Case1Mapper.INSTANCE.requestToParamCase1(req);
		System.out.println(param);
	}

	private void case1Start2() {
		Sandbox02Case1Request req = new Sandbox02Case1Request();
		req.setTextValue("aaaa");
		req.setIntValue("234");
		req.setBigDecimalValue("45000.123");
		req.setUtilDateValue("2025/01/01 11:22:33");
		req.setLocalDateValue("2025/01/01");

		// 日付にフォーマット指定あり
		Sandbox02Case1Param param = Sandbox02Case1Mapper.INSTANCE.requestToParamCase1WithFormat(req);
		System.out.println(param);
	}

	private void case2Start1() {

		Sandbox02Case2Result result = new Sandbox02Case2Result();
		result.setBigDecimalValue(new BigDecimal("123.456")); //toStringが使われる。toPlainStringではない
		result.setUtilDateValue(new Date());
		result.setLocalDateValue(LocalDate.now());
		result.setLocalDateTimeValue(LocalDateTime.now());

		Sandbox02Case2Response resp = Sandbox02Case2Mapper.INSTANCE.resultToResponse(result);
		System.out.println(resp);

	}

	private void case2Start2() {

		Sandbox02Case2Result result = new Sandbox02Case2Result();
		result.setBigDecimalValue(new BigDecimal("123.456")); //toStringが使われる。toPlainStringではない
		result.setUtilDateValue(new Date());
		result.setLocalDateValue(LocalDate.now());
		result.setLocalDateTimeValue(LocalDateTime.now());

		Sandbox02Case2Response resp = Sandbox02Case2Mapper.INSTANCE.resultToResponseWithFormat(result);
		System.out.println(resp);

	}

	private void case3Start1() {
		Sandbox02Case3FromDto from = new Sandbox02Case3FromDto();
		from.setDateValue("2026/05/01 11:22:33");
		from.setTimestampValue("2026/05/02 11:22:33");

		Sandbox02Case3ToDto to1 = Sandbox02Case3Mapper1.INSTANCE.fromTo(from);
		System.out.println(to1);

		Sandbox02Case3ToDto to2 = Sandbox02Case3Mapper2.INSTANCE.fromTo(from);
		System.out.println(to2);
	}


	private void case4Start1() {
		Sandbox02Case4FromDto from = new Sandbox02Case4FromDto();
		from.setDateValue01(new Date());
		from.setDateValue02(new Date());
		from.setDateValue03(new Date());
		from.setDateValue04(new Date());

		Sandbox02Case4ToDto to = Sandbox02Case4Mapper.INSTANCE.fromTo(from);
		System.out.println(to);
	}

}
