package in.nexa.operationalexecutive.app.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Cibil {


	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private int cibilId; 
	private int cibilScore;
	private Date cibilscoredDateTime;
	private String status;
	private String cibilRemark;
	public int getCibilId() {
		return cibilId;
	}
	public void setCibilId(int cibilId) {
		this.cibilId = cibilId;
	}
	public int getCibilScore() {
		return cibilScore;
	}
	public void setCibilScore(int cibilScore) {
		this.cibilScore = cibilScore;
	}
	public Date getCibilscoredDateTime() {
		return cibilscoredDateTime;
	}
	public void setCibilscoredDateTime(Date cibilscoredDateTime) {
		this.cibilscoredDateTime = cibilscoredDateTime;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCibilRemark() {
		return cibilRemark;
	}
	public void setCibilRemark(String cibilRemark) {
		this.cibilRemark = cibilRemark;
	}
	
	
}
