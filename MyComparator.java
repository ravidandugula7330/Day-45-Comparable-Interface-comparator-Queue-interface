package com.codegnan.collections;

import java.util.Comparator;

public class MyComparator implements Comparator {

	@Override
	public int compare(Object obj1, Object obj2) {
		/*Integer i1=(Integer)obj1;
		Integer i2=(Integer)obj2;
		/*if(i1<i2) {  //10<20
			return -10;
		}else {
			if(i1>i2) {
				return +100;
			}else {
				return 0;
			}
		}*/
		
		//return i1.compareTo(i2);
		//return -i1.compareTo(i2);//reverse(custom)
		//return i2.compareTo(i1);//decreasing order*/
		
		String s1=obj1.toString();
		String s2=obj2.toString();
		//default sorting order
		//return s1.compareTo(s2);  
		
		
		//for custom sorting order
		return -s1.compareTo(s2);
	}
	
}
