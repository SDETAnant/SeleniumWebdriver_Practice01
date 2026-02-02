package java8_FunctionalInterfaces;

import java.util.ArrayList;
import java.util.Collections;

public class ComparableDemo {
	public static void main(String ars[])

	{

		ArrayList<Student> list=new ArrayList<>();

		list.add( new Student(102, "Anant"));
		list.add( new Student(101, "Mahesh"));

		Collections.sort(list);

		for(Student s : list)
		{
			System.out.println(s.name+" "+s.rollNo);
		}
	}

}
