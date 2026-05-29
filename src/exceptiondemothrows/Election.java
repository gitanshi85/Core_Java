package exceptiondemothrows;

public class Election {
public void run() throws Exception{
	System.out.println("throws keyword");
}
public static void main(String[]args){
	Election ee =new Election();
	try {
		ee.run ();
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}

public void call() throws Exception {
	
	Election ec = new Election();
	         ec.run();
}
public void vote() throws Exception  {
	int age =17;
	if (age>=18) {
		System.out.println("you can vote");
		
	}
	else {
		throw new Exception("Invalid Age");
	}
}
}
