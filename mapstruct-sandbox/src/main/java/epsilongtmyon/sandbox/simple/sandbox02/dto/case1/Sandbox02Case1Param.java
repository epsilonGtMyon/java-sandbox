package epsilongtmyon.sandbox.simple.sandbox02.dto.case1;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

public class Sandbox02Case1Param {

	private String textValue;

	private int intValue;

	private BigDecimal bigDecimalValue;

	private Date utilDateValue;

	private LocalDate localDateValue;

	public String getTextValue() {
		return textValue;
	}

	public void setTextValue(String textValue) {
		this.textValue = textValue;
	}

	public int getIntValue() {
		return intValue;
	}

	public void setIntValue(int intValue) {
		this.intValue = intValue;
	}

	public BigDecimal getBigDecimalValue() {
		return bigDecimalValue;
	}

	public void setBigDecimalValue(BigDecimal bigDecimalValue) {
		this.bigDecimalValue = bigDecimalValue;
	}

	public Date getUtilDateValue() {
		return utilDateValue;
	}

	public void setUtilDateValue(Date utilDateValue) {
		this.utilDateValue = utilDateValue;
	}

	public LocalDate getLocalDateValue() {
		return localDateValue;
	}

	public void setLocalDateValue(LocalDate localDateValue) {
		this.localDateValue = localDateValue;
	}

	@Override
	public String toString() {
		return "Sandbox02Case1Param [textValue=" + textValue + ", intValue=" + intValue + ", bigDecimalValue="
				+ bigDecimalValue + ", utilDateValue=" + utilDateValue + ", localDateValue=" + localDateValue + "]";
	}

}
