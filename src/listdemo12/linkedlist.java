package listdemo12;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class linkedlist {
public static void main(String[] args) {
		
		List<Integer> list =new LinkedList<Integer>();
		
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
	System.out.println("list Size =:"+list.size());
	System.out.println(list);
	
	
	
}

}
