package epsilongtmyon.sandbox.simple.sandbox02.case3.dto;

import java.sql.Timestamp;
import java.util.Date;

public class Sandbox02Case3ToDto {

	private Date dateValue;

	private Timestamp timestampValue;

	public Date getDateValue() {
		return dateValue;
	}

	public void setDateValue(Date dateValue) {
		this.dateValue = dateValue;
	}

	public Timestamp getTimestampValue() {
		return timestampValue;
	}

	public void setTimestampValue(Timestamp timestampValue) {
		this.timestampValue = timestampValue;
	}

	@Override
	public String toString() {
		return "Sandbox02Case3ToDto [dateValue=" + dateValue + ", timestampValue=" + timestampValue + "]";
	}

}
