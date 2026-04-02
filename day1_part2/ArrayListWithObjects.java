package day1_part2;

class Student
{
	String name;
	int marks;
	
	Student(String name, int marks)
	{
		this.name = name;
		this.marks = marks;
	}
}

public class ArrayListWithObjects {
	public static void main(String[] args) {
		java.util.ArrayList<Student> list1 = new java.util.ArrayList<>();
		
		list1.add(new Student("Deepak", 98));
		list1.add(new Student("Kiran",99));
		
		for(Student s : list1) {
			if(s.marks > 98)
				System.out.println(s.name + " " + s.marks);
			
		}
	}
	
}
