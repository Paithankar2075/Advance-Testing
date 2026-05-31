package hooks;

public class B {

	
	public B(int a)
	{
		System.out.println("B class constructor is executing");
		
		System.out.println("argument a value is "+a);
	}
	
	
	
	public void m1B(int i)
	{
		System.out.println("m1 from B class is executing");
		
		System.out.println(i);
	}
	
	public static void main(String[] args) {
		
	}
}
