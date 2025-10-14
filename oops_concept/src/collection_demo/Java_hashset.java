package collection_demo;

import java.util.HashSet;

public class Java_hashset {

	public static void main(String[] args) {
		
		 HashSet<String> cities = new HashSet<String>();
		 
		 cities.add("Chennai");
	        cities.add("Mumbai");
	        cities.add("Delhi");
	        cities.add("Kolkata");
	        cities.add("Bangalore");
	        
	        System.out.println("List of Cities: " + cities);
	        for (String city : cities) {
	            System.out.println(city);
	        }
	    }
	}