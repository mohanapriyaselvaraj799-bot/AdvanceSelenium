package practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo2Test {
	
	@Test(groups="regression")
	public void bike()
	{
		Reporter.log("Fascino",true);
	}

}


