package AfterTest1;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Class2 {
	@AfterTest  //This is executed after every test module in testing.xml file
	public void ClassBefore1() 
	{
		System.out.println("This is executed after every test module1 in testing.xml file");
	}
	
	@Test  //This is called testNG annotation and will declare without main method
	public void ClassTwo()  //Test2
	{
		System.out.println("This is after test2 of class two");
	}
}
