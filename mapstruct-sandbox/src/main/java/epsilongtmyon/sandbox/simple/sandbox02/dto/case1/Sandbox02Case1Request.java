package epsilongtmyon.sandbox.simple.sandbox02.dto.case1;

public class Sandbox02Case1Request {

	private String textValue;

	private String intValue;

	private String bigDecimalValue;

	private String utilDateValue;

	private String localDateValue;

	public String getTextValue() {
		return textValue;
	}

	public void setTextValue(String textValue) {
		this.textValue = textValue;
	}

	public String getIntValue() {
		return intValue;
	}

	public void setIntValue(String intValue) {
		this.intValue = intValue;
	}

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

	@Override
	public String toString() {
		return "Sandbox02Case1Request [textValue=" + textValue + ", intValue=" + intValue + ", bigDecimalValue="
				+ bigDecimalValue + ", utilDateValue=" + utilDateValue + ", localDateValue=" + localDateValue + "]";
	}

}
