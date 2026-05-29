package exceptiondemo;
import java.util.Scanner;

public class Demo {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("num=:");

		int num = sc.nextInt();

		System.out.println("num1=:");

		int num1 = sc.nextInt();

		try {
			int div = num / num1;

			System.out.println("div=:" + div);
		} catch (Exception e) {
			e.printStackTrace();
			// System.out.println(e);

		}

		finally {
			sc.close();
			System.out.println("Finally block");

		}

		System.out.println("Compilation Continues...");

	}

}
