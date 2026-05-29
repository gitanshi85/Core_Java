package keywords1;

public class SmartPhone1 extends Phone1 {
	public SmartPhone1(int price) {
		super(2300);
		System.out.println("Price of the smartphoneis=:"+ price);
	}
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

