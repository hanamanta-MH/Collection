package ArrayListDemo;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class DifferentWaysToIterateOverList {

	public static void main(String[] args) {
		List<String> courses = Arrays.asList("C","C+","Java","Python","C#");
		
		//basic for Loop
		for (int i =0; i<courses.size();i++)
		{
			System.out.println(courses.get(i));
		}
		System.out.println("-----------------------------");
		//Enhanced For Each Loop
		for(String st:courses)
		{
			System.out.println(courses);
		}
		System.out.println("-----------------------------");
		//Basic loop with iterator
		for (Iterator iterator = courses.iterator(); iterator.hasNext();) 
		{
			String course= (String) iterator.next();
			System.out.println(course);
		}
		System.out.println("-----------------------------");
		//while loop
		Iterator<String> it = courses.iterator();
		while (it.hasNext()) {
			String course = (String) it.next();
			System.out.println(course);
		}
	}

}
