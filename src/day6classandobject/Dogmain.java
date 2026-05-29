package day6classandobject;

public class Dogmain {
	public static void main(String[] args) {
		Dog dg;
		dg = new Dog();
		System.out.println(dg);
		dg.bark();
		dg.eat();
		System.out.println(dg.tail);
		System.out.println(dg.eye);
		System.out.println("");
		dg = new Dog("Breed");
		
		dg.bark();
		dg.eat();
		System.out.println(dg.tail);
		System.out.println(dg.eye);
	}
}
