package keywords;

public class SmartPhone extends Phone {

	public void ram () {
		System.out.println("16 gb");
	}
	
	public void storage () {
		System.out.println("512 gb");
	}
	public void camera () {
		System.out.println("SmartPhone has 64 mp camera");
		
}
	public void display() {
		this.camear();//local refrence
		super.camear();//parent refrence
	}
}