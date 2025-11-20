package repositorylayer;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class books {
	@Id
	int bid;
	String bname;
	int rackid;
	int sid;
	int issuedate;
	public books() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public String getBname() {
		return bname;
	}
	public void setBname(String bname) {
		this.bname = bname;
	}
	public int getRackid() {
		return rackid;
	}
	public void setRackid(int rackid) {
		this.rackid = rackid;
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public int getIssuedate() {
		return issuedate;
	}
	public void setIssuedate(int issuedate) {
		this.issuedate = issuedate;
	}
	public books(int bid, String bname, int rackid, int sid, int issuedate) {
		super();
		this.bid = bid;
		this.bname = bname;
		this.rackid = rackid;
		this.sid = sid;
		this.issuedate = issuedate;
	}

}
