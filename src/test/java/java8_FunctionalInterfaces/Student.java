package java8_FunctionalInterfaces;

//here student class implements Comparable interfce
//comparable<Student> means this class can be compared with student objects

public class Student implements Comparable<Student>{
	
	int rollNo;
	String name;
	
	//contsructor to initialise the Student object
	public Student(int rollNo, String name)
	{
		this.rollNo=rollNo;
		this.name=name;
	}
	// step 3 : implement compareTo() method
	//this method will define the natural sorting order
	
	@Override
	public int compareTo(Student other)
	{
		// sorting students in ascending order of rollNo
		return this.rollNo - other.rollNo;
	}
      
}
