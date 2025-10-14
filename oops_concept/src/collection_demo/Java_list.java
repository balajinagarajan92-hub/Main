package collection_demo;

import java.util.ArrayList;

public class Java_list {

	public static void main(String[] args) {
		ArrayList<Object> al = new ArrayList<>();
		al.add(5);
		al.add(2);
		al.add(4);
		al.add(null);
		al.size();
		System.out.println(al);
		
		for (Object x : al) {
            System.out.println(x);
        }
		
		

	}}


