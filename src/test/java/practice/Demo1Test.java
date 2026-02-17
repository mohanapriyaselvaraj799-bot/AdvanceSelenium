package practice;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Demo1Test {
	
	@Test(groups="smoke")
	public void car()
	{
		System.out.println("Toyota");
		System.out.println("Honda City");
		
	}

}
