package methodcar;

public class Car {
	public void run () {
    	System.out.println("Car can run");
    }
    public void speed() {
    	System.out.println("Car has speed");
    }
    public void brake() {
        System.out.println("Car is braking.");
}
    public static void main(String[] args) {
		Car car = new Car();
		car.run();
		car.speed();
		car.brake();
	}
}
