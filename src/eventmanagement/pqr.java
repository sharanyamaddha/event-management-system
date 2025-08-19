package eventmanagement;
import java.util.*;
import java.io.*;
 
public class pqr {
 
    public static void main(String args[])
    {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
 
        pq.add(2);
        pq.add(1);
        pq.add(3);
 
        System.out.println("Initial PriorityQueue " + pq);
 
 
        System.out.println(pq.remove());
        System.out.println("Poll Method - " + pq.poll());
 
        System.out.println("Final PriorityQueue - " + pq);
    }
}
