package repositorylayer;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class studentinfo1 {
	@Id
	int sid;
	String name;
	String Course;
	int year;
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		this.sid = sid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	String course;
	public studentinfo1() {
		super();
		// TODO Auto-generated constructor stub
	}
	public studentinfo1(int sid, String name, String course) {
		super();
		this.sid = sid;
		this.name = name;
		this.course = course;
	}

}
