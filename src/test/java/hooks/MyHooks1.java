package hooks;

public class MyHooks1 {
	
	
	
	public MyHooks1()
	{
		
		System.out.println("Constructor is executing");
		
	}
	
	public void m1()
	{
		System.out.println("m1 is executing");
	}
	
	
	public void m2()
	{
		System.out.println("m1 is executing");
	}
	
	
	public static void main(String[] args) {
		
		new MyHooks1().m1();
	
	}

	

}
