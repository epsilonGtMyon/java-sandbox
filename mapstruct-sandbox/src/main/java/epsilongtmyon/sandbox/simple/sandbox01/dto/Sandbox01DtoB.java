package epsilongtmyon.sandbox.simple.sandbox01.dto;

import java.math.BigDecimal;

public class Sandbox01DtoB {

	private String value01;

	private Integer value02;

	private BigDecimal value03;

	// だけにある。
	private String onlyBValue01;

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

	public String getOnlyBValue01() {
		return onlyBValue01;
	}

	public void setOnlyBValue01(String onlyBValue01) {
		this.onlyBValue01 = onlyBValue01;
	}

	@Override
	public String toString() {
		return "Sandbox01DtoB [value01=" + value01 + ", value02=" + value02 + ", value03=" + value03 + ", onlyBValue01="
				+ onlyBValue01 + ", publicValue01=" + publicValue01 + "]";
	}

}
