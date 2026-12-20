package epsilongtmyon.sandbox.simple.sandbox02.case3.dto;

public class Sandbox02Case3FromDto {

	private String dateValue;

	private String timestampValue;

	public String getDateValue() {
		return dateValue;
	}

	public void setDateValue(String dateValue) {
		this.dateValue = dateValue;
	}

	public String getTimestampValue() {
		return timestampValue;
	}

	public void setTimestampValue(String timestampValue) {
		this.timestampValue = timestampValue;
	}

	@Override
	public String toString() {
		return "Sandbox02Case3FromDto [dateValue=" + dateValue + ", timestampValue=" + timestampValue + "]";
	}

}
