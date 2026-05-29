package mapdemo12;

import java.util.HashMap;

public class Demo {
public static void main(String[] args) {
		
		HashMap<Integer, String> map = new HashMap<>();
		
		
		map.put(1, "Shivam");
		map.put(2, "Satyam");
		map.put(3, "ram");
		map.put(2, "mohan");
		map.put(4, "ram");
		map.put(12, "Chirag");
		map.put(13, "payal");
		
		System.out.println(map);
		
		map.remove(1);
		
		map.remove(2);
		
		System.out.println(" ");
		System.out.println(map);
		
		
		
		
		
		
		

	}


}
