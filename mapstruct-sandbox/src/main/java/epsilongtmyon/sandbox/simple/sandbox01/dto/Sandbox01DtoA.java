package epsilongtmyon.sandbox.simple.sandbox01.dto;

import java.math.BigDecimal;

public class Sandbox01DtoA {

	private String value01;

	private Integer value02;

	private BigDecimal value03;

	// Aだけにある。
	private String onlyAValue01;

	// publicフィールド(getter/setterなし)
	public String publicValue01;

	public String getValue01() {
		return value01;
	}

	public void setValue01(String value01) {
		this.value01 = value01;
	}

	public Integer getValue02() {
		return value02;
	}

	public void setValue02(Integer value02) {
		this.value02 = value02;
	}

	public BigDecimal getValue03() {
		return value03;
	}

	public void setValue03(BigDecimal value03) {
		this.value03 = value03;
	}

	public String getOnlyAValue01() {
		return onlyAValue01;
	}

	public void setOnlyAValue01(String onlyAValue01) {
		this.onlyAValue01 = onlyAValue01;
	}

	@Override
	public String toString() {
		return "Sandbox01DtoA [value01=" + value01 + ", value02=" + value02 + ", value03=" + value03 + ", onlyAValue01="
				+ onlyAValue01 + ", publicValue01=" + publicValue01 + "]";
	}

}
