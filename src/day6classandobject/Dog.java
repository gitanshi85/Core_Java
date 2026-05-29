package day6classandobject;

public class Dog {
int tail =1;
int eye = 2;
public Dog() {
	System.out.println("I am a Dog constructor");
}
public Dog(String breed) {
	System.out.println("Breed=:"+breed);
}
public void eat() {
	System.out.println("Dog can eat");
}
public void bark() {
	System.out.println("Dog can bark");
}
}
