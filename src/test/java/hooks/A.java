package hooks;

public class A {
	
	
	public A()
	{
		System.out.println("Inside constructor A");
	}
	
	
	public void m1()
	{
		System.out.println("m1 is executing");
	}
	
	
	public static void main(String[] args) {
		B obj = new B(5);
		
		obj.m1B(5);
	}

}
