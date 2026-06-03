package LinkedListDemo;
import java.util.LinkedList;
public class LinkedListExmpl {

	public static void main(String[] args) {
		LinkedList<String> ls=new LinkedList<>();
		ls.add("apple");
		ls.add("banana");
		System.out.println(ls);
		ls.addFirst("mango"); //this method is from Deque interface
		System.out.println(ls);
		ls.addLast("orange"); //this method is from Deque interface
		System.out.println(ls);
		ls.add(0, "graps");
		System.out.println(ls);

		//Retrieve data
		System.out.println(ls.getFirst());
		System.out.println(ls.getLast());
		System.out.println(ls.get(2));
		//remove data
		ls.remove("apple");
		ls.removeFirst();
		ls.removeLast();
		System.out.println(ls);
		ls.removeAll(ls); //or use Clear() method
		System.out.println(ls.isEmpty());
	}

}
