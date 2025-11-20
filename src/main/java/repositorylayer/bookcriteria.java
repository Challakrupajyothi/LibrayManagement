package repositorylayer;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class bookcriteria {
	@Id
	@Column(name="degree")
	String degree;
	int noofdays;
	int noofbooks;
	
	public bookcriteria() {
		super();
		// TODO Auto-generated constructor stub
	}
	public bookcriteria(String degree, int noofdays, int noofbooks) {
		super();
		this.degree = degree;
		this.noofdays = noofdays;
		this.noofbooks = noofbooks;
	}
	public String getDegree() {
		return degree;
	}
	public void setDegree(String degree) {
		this.degree = degree;
	}
	public int getNoofdays() {
		return noofdays;
	}
	public void setNoofdays(int noofdays) {
		this.noofdays = noofdays;
	}
	public int getNoofbooks() {
		return noofbooks;
	}
	public void setNoofbooks(int noofbooks) {
		this.noofbooks = noofbooks;
	}

}
