package execptionhandling;
import java.util.Scanner;

public class Handling {
	static void tiMethod(int n) {
		try {
			System.out.println("10000");
			tilMethod(n);
			System.out.println("coders");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	 static void tilMethod(int n) {
		try {
			int div=10/n;
			System.out.println("completed");
		} catch (ArithmeticException e) {
			System.out.println("Exception :-"+e.getMessage());
			
		}
		finally {
			System.out.println("Finally");
		}
		
	}
	 static class Test {
			public static void main(String[] args) {
				Scanner sc=new Scanner(System.in);
				System.out.println("Enter the number");
				int n=sc.nextInt();
				Handling.tiMethod(n);
			}

		}
}

