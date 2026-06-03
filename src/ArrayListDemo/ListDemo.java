package ArrayListDemo;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {

	public static void main(String[] args) {
		List<String> ls=new ArrayList<>();
		ls.add("Ele1"); //0
		ls.add("Ele3"); //1
		ls.add("Ele2"); //2
		ls.add("Ele1"); //3
		ls.add(null);	//4
	System.out.println(ls.get(0));          //Ele1
	System.out.println(ls.size());          //5
	System.out.println(ls.contains("Ele2"));//true
	System.out.println(ls.isEmpty());       //false
	ls.set(0, "Ele5");						
	System.out.println(ls);                 //[Ele5, Ele3, Ele2, Ele1, null]
	ls.remove(4);                          
	System.out.println(ls);                 //[Ele5, Ele3, Ele2, Ele1]
	ls.removeAll(ls);                       
	System.out.println(ls);                 //[]
	System.out.println(ls.isEmpty());       //true


		}

}
