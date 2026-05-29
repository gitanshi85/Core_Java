package Day2;

public class Demo4 {
	public static void main(String[] args) {
		String opr = "%";
		int num =10;
		int num1=3;
		if(opr.equals("+")) {
			int sum =num+num1;
			System.out.println("The sum=:"+sum);
			
		}else if(opr.equals("-")) {
			int sub =num - num1;
				System.out.println("The sub =:" + sub);
	}else if (opr.equals("*")) {
		int mul=num * num1;
		System.out.println("The mul=:"+ mul);
	}else if(opr.equals("/")) {
		float div =num/num1;
		System.out.println("The div=:"+div);
	}else if(opr.equals("%")) {
		float mod = num% num1;
		System.out.println("The mod=:"+ mod);
	}else {
		System.out.println("Invalid Operator");
	}
		
		
		
	}
		
		
		
		
		
		
		
		
		
		
		
		
		

	
}

