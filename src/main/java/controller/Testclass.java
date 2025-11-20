package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import servicelayer.Testclass2;

@Component
public class Testclass {
	Testclass2 t;
//	public Testclass(Testclass2 t1)
//	{
//		this.t=t1;
//		t.hello();
//	}
	@Autowired
	public void setMethod(Testclass2 t1)
	{
		this.t=t1;
		String s1=t1.hello();
		System.out.println(s1);
		
	}
	
}
