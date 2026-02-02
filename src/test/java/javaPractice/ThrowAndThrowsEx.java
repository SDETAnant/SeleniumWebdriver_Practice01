package javaPractice;

public class ThrowAndThrowsEx {
	public  void checkage(int age)
	{
		if(age<18)
		{
			throw new ArithmeticException(" not eligible to vote");
		}
		else 
		{
			System.out.println("eligible to vote");
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ThrowAndThrowsEx obj=new ThrowAndThrowsEx();
		obj.checkage(67);

	}

}
