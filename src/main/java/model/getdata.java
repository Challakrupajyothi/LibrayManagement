package model;

public class getdata {
	private int id;
	private String name;
	private String Category;
	
	public getdata() {
		super();
		// TODO Auto-generated constructor stub
	}
	public getdata(int id, String name, String category) {
		super();
		this.id = id;
		this.name = name;
		Category = category;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCategory() {
		return Category;
	}
	public void setCategory(String category) {
		Category = category;
	}
	

}
