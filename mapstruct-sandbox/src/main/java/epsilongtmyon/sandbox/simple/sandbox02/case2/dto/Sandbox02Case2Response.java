package epsilongtmyon.sandbox.simple.sandbox02.case2.dto;

public class Sandbox02Case2Response {

	private String bigDecimalValue;

	private String utilDateValue;

	private String localDateValue;

	private String localDateTimeValue;

	public String getBigDecimalValue() {
		return bigDecimalValue;
	}

	public void setBigDecimalValue(String bigDecimalValue) {
		this.bigDecimalValue = bigDecimalValue;
	}

	public String getUtilDateValue() {
		return utilDateValue;
	}

	public void setUtilDateValue(String utilDateValue) {
		this.utilDateValue = utilDateValue;
	}

	public String getLocalDateValue() {
		return localDateValue;
	}

	public void setLocalDateValue(String localDateValue) {
		this.localDateValue = localDateValue;
	}

	public String getLocalDateTimeValue() {
		return localDateTimeValue;
	}

	public void setLocalDateTimeValue(String localDateTimeValue) {
		this.localDateTimeValue = localDateTimeValue;
	}

	@Override
	public String toString() {
		return "Sandbox02Case2Response [bigDecimalValue=" + bigDecimalValue + ", utilDateValue=" + utilDateValue
				+ ", localDateValue=" + localDateValue + ", localDateTimeValue=" + localDateTimeValue + "]";
	}

}
