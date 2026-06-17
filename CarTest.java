package execptionhandling;

import java.util.Scanner;

public class CarTest {
	static void Stop(String msg) {
		try {
			if(msg.equals("stop")) {
				throw new CarStopped("Car is stopped");
			}
			else {
				System.out.println("Car not stalled");
				
			}	
		}
		catch(CarStopped e) {
			System.out.println(e.getMessage());
			
		}
	}
	static void puncture(String msg) {
		try {
			if(msg.equals("puncture")) {
				throw new CarPuncture("Car isPunctured");
			}
			else {
				System.out.println("Car not punctured");
			}
		}
		catch(CarPuncture e) {
			System.out.println(e.getMessage());
			
		}
			
	}
	static void  carHeat(int temp) {
		try {
			if(temp>50) {
				throw new CarHeat( "Car isheated more than 50 degrees");
			}
			else {
				System.out.println("Car not stalled");
			}
			
		} catch (CarHeat e) {
			System.out.println(e.getMessage());
			
		}
		
	}
		 static class CarStopped extends Exception{
			 CarStopped(String msg){
				 super(msg);
			 }
		}
		 static class  CarPuncture extends Exception{
			 CarPuncture(String msg){
				 super(msg);
			 }
		}
		 static class CarHeat extends Exception{
			CarHeat(String msg){
				super(msg);
			}
		}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the probelm");
		String msg=sc.next();
		if(msg.equals("stop")) {
			Stop(msg);
		}
		else if(msg.equals("puncture")) {
			puncture(msg);
		}
		else if(msg.equals("carheat")) {
			System.out.println("Enter the heat");
			int temp=sc.nextInt();
			carHeat(temp);
		}
		else {
			System.out.println("invalid input");
		}
		
		
	}
	

}
