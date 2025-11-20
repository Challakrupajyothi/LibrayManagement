package repositorylayer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Repository;

import model.rack;
@Repository
@ComponentScan(basePackages = {"com.example.LibraryManagement", "model"})
public class Hrepository {
	public int getrepodata(String category) throws Exception
	{
		Configuration c = new Configuration().configure("hibernate.cfg.xml");
	    SessionFactory sdf = c.buildSessionFactory();
	    Session se = sdf.openSession();
	    String query = "SELECT rid FROM rack WHERE category = :category";
	    Query q=se.createNativeQuery(query,rack.class);
	    q.setParameter("category", category);
	    Integer rid = (Integer) q.getSingleResult();
	    se.close();
	    return rid;
	}
	@SuppressWarnings("deprecation")
	public int getonofdays(String course) throws Exception
	{
		int booksDays = 0;
		Configuration c = new Configuration().configure("hibernate.cfg.xml");
	    SessionFactory sdf = c.buildSessionFactory();
	    Session se = sdf.openSession();
      
            String sql = "SELECT * FROM bookcriteria WHERE degree = :degree";
            Query query = se.createNativeQuery(sql,bookcriteria.class);
            query.setParameter("degree", course);
            bookcriteria b= (bookcriteria) query.getSingleResult();

        return b.getNoofdays();
	}
	public int calculateDays(int bid) {
        int days = 0;
        
        		Configuration c = new Configuration().configure("hibernate.cfg.xml");
        		SessionFactory sdf = c.buildSessionFactory();
        		Session se = sdf.openSession();
            String sql = "SELECT DATEDIFF(CURDATE(), issuedate) AS days_difference FROM books WHERE sid = :bid";
            Query query = se.createNativeQuery(sql,books.class);
            query.setParameter("bid", bid);
            days = (int) query.getSingleResult();
        return days;
    }
	public String getcourse(int sid) throws Exception
	{
	String course="";
	Configuration c = new Configuration().configure("hibernate.cfg.xml");
	SessionFactory sdf = c.buildSessionFactory();
	Session se = sdf.openSession();
	String sql = "select * from studentinfo1 where sid = :sid";
	Query q = se.createNativeQuery(sql, studentinfo1.class);  // maps to entity
	q.setParameter("sid", sid);

	studentinfo1 student = (studentinfo1) q.getSingleResult();
	return student.getCourse();
		
	}

}
