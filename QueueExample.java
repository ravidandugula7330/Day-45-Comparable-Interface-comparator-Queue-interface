package com.codegnan.collections;

import java.util.PriorityQueue;

public class QueueExample {

	public static void main(String[] args) {
		/*PriorityQueue<Integer> pq= new PriorityQueue<>(new PriorityComparator());
		pq.add(5);
		pq.add(3);
		pq.add(1);
		pq.add(4);
		pq.add(2);
		pq.add(6);
		System.out.println(pq);*/
		PriorityQueue<Product> pq= new PriorityQueue<>(new PriorityComparator());
		pq.add(new Product(1,"laptop",56430));
		pq.add(new Product(10,"phone",6430));
		pq.add(new Product(3,"watch",430));
		pq.add(new Product(17,"pen",30));
		pq.add(new Product(5,"shoe",3000));
		System.out.println(pq);
		for(Product p:pq) {
			System.out.println(p);
		}
	}

}
