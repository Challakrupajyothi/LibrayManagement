package servicelayer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Service;


import model.issuebookmodel;
import model.rack;

import repositorylayer.Hrepository;
import repositorylayer.repositrylayer;

@Service
@ComponentScan(basePackages = {"com.example.LibraryManagement", "repositorylayer"})
public class Servicelayer 
{
	@Autowired
	repositrylayer r;
	@Autowired
	Hrepository h1;

	int n=0;
	public void getdate(int id,String category,String name) throws Exception
	{
//		rack rackid=d2.findByCategory(category);
		int rackid=r.getrepodata(category);
		System.out.print(category);
		if(rackid==0)
		{
			System.out.println("error");
		}
		else
		{
			n=r.addbookdata(id, name, rackid);
			
		}
		if(n!=0)
		{
			System.out.println("Sucess");
		}
	}
	public void validstudent(issuebookmodel i) throws Exception
	{
		String degree=r.validid(i.getSid());
		if(degree!="")
		{
			int books=r.noofdays(degree);
			System.out.println(books);
			int noiss=r.getNoOfBookIssued(i.getSid());
			System.out.println(noiss);
			int sid=r.checkingforavaliablitity(i.getBid());
			if(noiss<books && sid==0)
			{
				
				int res=r.issueBook(i);
				System.out.println(res);
				if(res!=0)
				{
					System.out.println("book "+i.getBid()+"is issued to the student"+i.getSid());
				}
				else
				{
					System.out.println("Not issued");
				}
			}
			else
			{
				System.out.println("limit of books is completed");
			}
		}
		else
		{
			System.out.println("Not vaild user");
		}
	}
	public void isbookAvaliable(int bid) throws Exception
	{
		int sid=r.checkingforavaliablitity(bid);
		if(sid==0)
		{
			System.out.println("Avaliable");
		}
		else
		{
			System.out.println("Not Avalible");
		}
	}
	public float getfine(int bid) throws Exception
	{
		float fineAmount=0.0f;
		String course=h1.getcourse(bid);
		int noofdays=h1.getonofdays(course);
		int days=h1.calculateDays(bid);
		if(days>noofdays)
		{
			fineAmount=(float) (10*(days-noofdays));
		}
		return fineAmount;
	}
}
