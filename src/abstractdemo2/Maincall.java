package abstractdemo2;

public class Maincall {

	public static void main(String[] args) {
		Build1 bd1 = new TestStep();
		bd1.login();
		bd1.signup();
     System.out.println("");
     
     Build2 bd2 = new TestStep();
    bd2.add_to_cart(); 
    bd2.payment_gateway();
    System.out.println("");
    TestStep st = new TestStep();

	st.login();
	st.signup();
	st.add_to_cart();
	st.payment_gateway();
	st.demo();
	st.beta_build();


	

	}
	
}
