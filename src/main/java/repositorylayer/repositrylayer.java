package repositorylayer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Repository;

import model.issuebookmodel;
import model.utility;

@Repository
@ComponentScan(basePackages = {"com.example.LibraryManagement", "model"})
public class repositrylayer {
	@Autowired
	utility u;
	public int getrepodata(String category) throws Exception
	{
		int rackid=0;
		String sql="Select rid from rack where category=?";
		Connection con=u.getConnection();
		PreparedStatement pst=con.prepareStatement(sql);
		pst.setString(1, category);
		ResultSet rs=pst.executeQuery();
		while(rs.next())
		{
			rackid=rs.getInt(1);
		}
		System.out.println(rackid);
		return rackid;
		
	}
	public int addbookdata(int id,String name,int rackid) throws Exception
	{
		String sql="insert into books(bid,bname,rackid,sid,issuedate) values(?,?,?,0,0)";
		Connection con=u.getConnection();
		PreparedStatement pst=con.prepareStatement(sql);
		pst.setInt(1, id);
		pst.setString(2, name);
		pst.setInt(3, rackid);
		int n=pst.executeUpdate();
		return n;
	}
	public String validid(int id) throws Exception
	
	{
		String degree="";
		String sql="select * from studentinfo1 where sid=?";
		Connection con=u.getConnection();
		PreparedStatement pst=con.prepareStatement(sql);
		pst.setInt(1,id);
		ResultSet rs=pst.executeQuery();
		while(rs.next())
		{
			degree=rs.getString(3);
			System.out.println(degree);		}
		return degree;
		}
	public int noofdays(String degree) throws Exception
	{
		int books=0;
		String sql="select * from bookcriteria where degree=?";
		Connection con=u.getConnection();
		PreparedStatement pst=con.prepareStatement(sql);
		pst.setString(1, degree);
		ResultSet rs=pst.executeQuery();
		while(rs.next())
		{
			books=rs.getInt(1);
		}
		return books;
	}
	
	public int getNoOfBookIssued(int sid) {
		int noOfBooks = 0;
		try {
			Connection con = u.getConnection();
			
			String query = "select count(bname) from books where sid = ?";
			
			PreparedStatement pst = con.prepareStatement(query);
			
			pst.setInt(1, sid);
			
			ResultSet rs = pst.executeQuery();
			
			while(rs.next()) {
				noOfBooks = rs.getInt(1);
			}
			
			con.close();
			
		}catch(Exception e) {
			System.out.println("exception while adding the book");
		}
		return noOfBooks;
	}

	public int issueBook(issuebookmodel book) {
		int res = 0;
		try {
			Connection con = u.getConnection();
			
			String query = "update books set sid = ?,issuedate=curDate() where bid = ?";
			
			PreparedStatement pst = con.prepareStatement(query);
			
			pst.setInt(1,book.getSid());
			pst.setInt(2,book.getBid());
			
			res = pst.executeUpdate();
			
			con.close();
			
		}catch(Exception e) {
			System.out.println("exception while adding the book");
		}
		return res;
	}
public int checkingforavaliablitity(int bid) throws Exception
	{
	int sid=0;
	Connection con = u.getConnection();
	String query = "select sid from books where bid=?";
	PreparedStatement pst = con.prepareStatement(query);
	pst.setInt(1,bid);
	ResultSet rs=pst.executeQuery();
	while(rs.next())
	{
		sid=rs.getInt(1);
	}
	
	con.close();
	return sid;		
	}
public String getcourse(int sid) throws Exception
{
String course="";
Connection con = u.getConnection();
String query = "select course from studentinfo1 where sid=?";
PreparedStatement pst = con.prepareStatement(query);
pst.setInt(1,sid);
ResultSet rs=pst.executeQuery();
while(rs.next())
{
	course=rs.getString(1);
}

con.close();
return course;		
}
public int getonofdays(String course) throws Exception
{
	int booksdays=0;
	String sql="select * from bookcriteria where degree=?";
	Connection con=u.getConnection();
	PreparedStatement pst=con.prepareStatement(sql);
	pst.setString(1, course);
	ResultSet rs=pst.executeQuery();
	while(rs.next())
	{
		booksdays=rs.getInt(2);
	}
	return booksdays;	
}
public int calculatedays(int bid) throws Exception
{
	int days=0;
	String sql="SELECT DATEDIFF(CURDATE(),issuedate) AS days_difference from books where bid=?";
	Connection con=u.getConnection();
	PreparedStatement pst=con.prepareStatement(sql);
	pst.setInt(1, bid);
	ResultSet rs=pst.executeQuery();
	while(rs.next())
	{
		days=rs.getInt(1);
	}
	return days;	
}

		
		
}
