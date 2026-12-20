package epsilongtmyon.sandbox.simple.sandbox01;

import java.math.BigDecimal;

import epsilongtmyon.sandbox.simple.sandbox01.dto.Sandbox01DtoA;
import epsilongtmyon.sandbox.simple.sandbox01.dto.Sandbox01DtoB;

/*
 * とりあえず
 * 
 */
public class Sandbox01Main {

	public static void main(String[] args) {

		Sandbox01Main main = new Sandbox01Main();

		main.start1();
		main.start2();
	}

	/*
	 * シンプルなマッピング
	 */
	private void start1() {

		Sandbox01DtoA dtoA1 = new Sandbox01DtoA();
		dtoA1.setValue01("ABC");
		dtoA1.setValue02(123);
		dtoA1.setValue03(new BigDecimal("1234.56"));
		dtoA1.publicValue01 = "pABC";
		dtoA1.setOnlyAValue01("onlyA");

		// まったく同じ型
		Sandbox01DtoA mapAtoA1 = Sandbox01Mapper.INSTANCE.mapAtoA(dtoA1);
		System.out.println(mapAtoA1);
		
		// 異なる型
		Sandbox01DtoB mapAtoB1 = Sandbox01Mapper.INSTANCE.mapAtoB(dtoA1);
		System.out.println(mapAtoB1);

	}

	/*
	 * 名称違いのものに対して、from-toの名称を与える。
	 */
	private void start2() {
		Sandbox01DtoA dtoA1 = new Sandbox01DtoA();
		dtoA1.setValue01("ABC");
		dtoA1.setValue02(123);
		dtoA1.setValue03(new BigDecimal("1234.56"));
		dtoA1.publicValue01 = "pABC";
		dtoA1.setOnlyAValue01("onlyA");

		// 明示的にマッピングを追加
		Sandbox01DtoB mapAtoBWithOnlyA1 = Sandbox01Mapper.INSTANCE.mapAtoBWithOnlyA(dtoA1);
		System.out.println(mapAtoBWithOnlyA1);

	}
}
