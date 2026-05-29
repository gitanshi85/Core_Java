package keywords2;
//you can not inherit a final class

public class Demo {
	// final variable :- you can not change its value
		final int a = 7;

		// you can not override a final method
		public void run() {

			// a = 6;
			System.out.println("Person can run");
		}

		public void walk() {
			System.out.println("Prson can walk");
		}

		public void eat() {
			System.out.println("Person can eat");
		}

	}

