package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import model.getdata;
import model.issuebookmodel;
import servicelayer.Servicelayer;

@RestController
@RequestMapping("/hello")
@ComponentScan(basePackages = {"com.example.LibraryManagement", "servicelayer"})
public class Bookdata {
	@Autowired
	Servicelayer s;
	
	@PostMapping("/getdata")
	public void senddata(@RequestBody getdata b) throws Exception
	{
		System.out.print(b.getId());
		System.out.println(b.getCategory());
		s.getdate(b.getId(),b.getCategory(),b.getName());
	}
	@PostMapping("/issuebook")
	public void issuebook(@RequestBody issuebookmodel im) throws Exception
	{
	s.validstudent(im);	
	}
	@GetMapping("/getbook")
	public void getbook(@RequestParam int bid)
	{
		try {
			s.isbookAvaliable(bid);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	@GetMapping("/fineAmount")
	public String getfineAmount(@RequestParam int bid) throws Exception
	{
		float fine=s.getfine(bid);
		String st="Fine on this book "+fine+"on the book id "+bid;
		return st;
	}

}
