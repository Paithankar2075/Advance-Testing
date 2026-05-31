package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.BeforeStep;

public class MyHooks {
	
	@Before(value= "@sanity", order = 1)
	public void beforeHook1()
	{
		System.out.println("Before hook1 is executing");
	}
	
	@Before(order = 2)
	public void beforeHook2()
	{
		System.out.println("Before hook2 is executing");
	}
	

	@After("@regression")
	public void afterHook2()
	{
		System.out.println("After hook2 is executing");
	}
	
	
	@BeforeStep("@functional")
	public void beforestep1()
	{
		System.out.println("Before step1 is executing");
	}
	

	@AfterStep("@functional")
	public void afterStep1()
	{
		System.out.println("After step1 is executing");
	}
	
	
	@BeforeAll(order = 1)
	public static void beforeAll1()
	{
		System.out.println("Before all1 is executing");
	}
	
	@BeforeAll(order = 2)
	public static void beforeAll2()
	{
		System.out.println("Before all2 is executing");
	}
	
	
	@AfterAll(order = 1)
	public static void afterAll1()
	{
		System.out.println("After all1 is executing");
	}
	
	@AfterAll(order = 2)
	public static void afterAll2()
	{
		System.out.println("After all2 is executing");
	}


	
	
}
