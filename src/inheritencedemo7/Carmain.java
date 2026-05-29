package inheritencedemo7;

public class Carmain {
public static void main(String[] args) {
	
	Car cc = new Car();
	cc.speed();
	cc.run();
	
	System.out.println("");
	SuperCar sc= new SuperCar();
	sc.torque();
	sc.run();
	sc.speed();
	System.out.println("");
	
	RacingCar rc= new RacingCar();
	rc.speed();
	rc.run();
	rc.torque();
	rc.rpm();
}
}
