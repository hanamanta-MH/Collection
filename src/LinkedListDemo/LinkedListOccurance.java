package LinkedListDemo;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListOccurance {

	public static void main(String[] args) {
		LinkedList<String> ls=new LinkedList<>();
		ls.add("apple");
		ls.add("banana");
		ls.add("banana");
		ls.add("Mango");
		ls.add("Graps");
		System.out.println(ls.indexOf("Mango"));
		System.out.println(ls.lastIndexOf("banana"));
		
		//Iterator=====1
		Iterator<String>it = ls.iterator();
		while (it.hasNext()) {
			String string = (String) it.next();
			System.out.println(string);
		}
		System.out.println("======================");
		//forEach loop=====2
		ls.forEach((element)-> {
			System.out.println(element);
		});
		System.out.println("======================");
		//for each advanced loop====3
		for (Iterator iterator = ls.iterator(); iterator.hasNext();) {
			String string = (String) iterator.next();
			System.out.println(string);
		}
			System.out.println("======================");
		//second method ====4
		for(String el:ls)
		{
			System.out.println(el);
		}
		System.out.println("======================");
		//simple for loop
		for(int i =0;i<ls.size();i++)
		{
			System.out.println(ls.get(i));
		}
		}
		}
		

	


