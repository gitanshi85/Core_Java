package abstractdemo2;

public class TestStep extends demo_build implements Build1, Build2 {

	
	public void login() {
		System.out.println("Login Test Case");
		
	}

	
	public void signup() {
		
		System.out.println("Signup Test Case");
	}


	
	public void add_to_cart() {
		System.out.println("Add To Cart");            
		
	}


	
	public void payment_gateway() {
		System.out.println("Payment_gateway");  
	}


	@Override
	public void beta_build() {
		System.out.println("Client_side_test");
	}

}
