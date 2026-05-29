package arraydemo1;

public class Array {
public static void main(String[] args) {
	int arr[]= {10,20,30,40,50,60};
	//size=6
	//index=0-5
	System.out.println(arr[0]);
	System.out.println(arr[4]);
	int sum=0;
	/*
	 * for(int i=0;i<=5;i++) { sum=sum+arr[i];
	 * 
	 * }
	 */
	for(int vl:arr) {
		sum=sum +vl; 
      }
	System.out.println("The sum of arrray=:"+sum);
	int length=arr.length;
	
	float average=sum/length;
	System.out.println("The average is = "+average);
	
	
	}
}
