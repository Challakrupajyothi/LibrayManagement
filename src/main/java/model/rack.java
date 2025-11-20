package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class rack {
	@Id
	int rid;
	@Column(name="category")
	String category;
	@Override
	public String toString() {
		return "rack [rid=" + rid + ", catagory=" + category + "]";
	}
	public rack() {
		super();
		// TODO Auto-generated constructor stub
	}
	public rack(int rid, String category) {
		super();
		this.rid = rid;
		this.category = category;
	}
	public int getRid() {
		return rid;
	}
	public void setRid(int rid) {
		this.rid = rid;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String catagory) {
		this.category = catagory;
	}

}
