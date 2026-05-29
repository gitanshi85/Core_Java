package listdemo12;

import java.util.ArrayList;
import java.util.List;

public class Demo {
public static void main(String[] args) {
	
	List<Integer> list =new ArrayList<Integer>();
	
	list.add(12);
	list.add(5);
	list.add(3);
	
	list.add(12);
	list.add(5);
	list.add(3);
	
	list.add(12);
	list.add(5);
	list.add(3);
	
	list.add(12);
	list.add(5);
	list.add(3);
	
	System.out.println("list Size =:"+list.size());
	System.out.println(list);
	System.out.println(" ");
	
	list.add(12);
	list.add(5);
	list.add(3);
	
	list.add(12);
	list.add(5);
	list.add(3);
	
	list.add(12);
	list.add(5);
	list.add(3);
	
	list.add(12);
	list.add(5);
	list.add(3);
	
	System.out.println("list Size =:"+list.size());
	System.out.println(list);
	System.out.println(" ");
	//it shows that the array list is dynamic//
	
	list.add(1);
	list.add(2);
	list.add(3);
	list.add(4);
	list.add(5);
	list.add(6);
	list.add(7);
	list.add(8);
	list.add(9);
	list.add(10);
	
	System.out.println("list Size =:"+list.size());
	System.out.println(list);
	
	list.remove(3);
	list.remove(7);
	
	
	System.out.println(" ");
	
	
}
}
