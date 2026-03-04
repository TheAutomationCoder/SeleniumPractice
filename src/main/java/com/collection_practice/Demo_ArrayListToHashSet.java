package com.collection_practice;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class Demo_ArrayListToHashSet {
	
	
	
	
	public static void main(String[] args) {
		
		
		ArrayList l1 = new ArrayList(); 
		l1.add("Vaibhav");
		l1.add(35);
		l1.add(true);
		l1.add(null);
		l1.add("viha");
		l1.add("Vidisha");
		l1.add("Vaibhav");
		
		Iterator it = l1.iterator();
		
		/*while( it.hasNext()) {
			System.out.println();
			System.out.println(it.next());
		}*/
			
			
			
		HashSet h1 = new HashSet(l1);
		
		Iterator it1 = h1.iterator();
		while (it1.hasNext()) {
			
			System.out.println(it1.next());
		}
			
			
	     }
		
		
	}
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


