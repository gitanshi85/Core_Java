package inheritdemo1;

public class Customer_Build extends Build1 {
	public void filter() {
		System.out.println("Customer need custom filer");
	}
	
	
	public void payemnt_gateway() {
		System.out.println("upi , credit_card,debit_card");
	}

}
