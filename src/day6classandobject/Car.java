package day6classandobject;

public class Car {
	
	String  color = "Blue";
	int price = 1000 ;
	
	public void run() {
		System.out.println("Car can run");
	}
	
	public void stop() {
		System.out.println("Car can stop");
	}
	
	public static void main(String[] args) {
		Car car = new Car();
		car.run();
		car.stop();
	}
}
	
