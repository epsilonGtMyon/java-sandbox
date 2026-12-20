package epsilongtmyon.sandbox.simple.sandbox02.case2.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class Sandbox02Case2Result {

	private BigDecimal bigDecimalValue;

	private Date utilDateValue;

	private LocalDate localDateValue;

	private LocalDateTime localDateTimeValue;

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

	public LocalDateTime getLocalDateTimeValue() {
		return localDateTimeValue;
	}

	public void setLocalDateTimeValue(LocalDateTime localDateTimeValue) {
		this.localDateTimeValue = localDateTimeValue;
	}

	@Override
	public String toString() {
		return "Sandbox02Case2Result [bigDecimalValue=" + bigDecimalValue + ", utilDateValue=" + utilDateValue
				+ ", localDateValue=" + localDateValue + ", localDateTimeValue=" + localDateTimeValue + "]";
	}

}
