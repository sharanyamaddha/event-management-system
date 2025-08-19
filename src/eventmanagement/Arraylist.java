package eventmanagement;
import java.util.*;
public class Arraylist {
 public static void main(String args[]) {
	 Vector<Integer> a = new Vector<Integer>(3,2);
	 Vector<Integer> b = new Vector<Integer>(3,2);
	 Stack<Integer> c = new Stack<Integer>();
	 
	 c.push(1);
	 c.push(3);
	 c.push(5);
	 System.out.println(c.peek());
	
	 c.pop();
	 System.out.println(c);
	 a.add(2);
	 a.add(3);
	 a.add(4);
	 a.add(5);
	 b.add(3);
	 b.add(4);
	 b.add(5);
	 if(a.contains(2)) {
		 System.out.println("Hi");
	 }
	 System.out.println(a.capacity());
	 Iterator itr = a.iterator();
	 while(itr.hasNext()) {
		 System.out.println(itr.next());
	 }
	 a.addAll(b);
	 b.clear();
	 System.out.println(b);
	 System.out.println(a);
	 System.out.println(a.capacity());
 }
}
