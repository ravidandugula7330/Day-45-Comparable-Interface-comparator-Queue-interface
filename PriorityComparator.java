package com.codegnan.collections;

import java.util.Comparator;

public class PriorityComparator implements Comparator<Product> {

	@Override
	public int compare(Product p1, Product p2) {
		//with id
		//return Integer.compare(p1.getId(), p2.getId());
		//with name
		//return p1.getName().compareTo(p2.getName());
		//with price
		return Double.compare(p1.getPrice(), p2.getPrice());
	}

	/*@Override
	public int compare(Object o1, Object o2) {
		Integer i1=(Integer)o1;
		Integer i2=(Integer)o2;
		//return i1.compareTo(i2);
		return -i1.compareTo(i2);
	}*/

}
