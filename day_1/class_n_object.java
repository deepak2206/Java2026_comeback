package day_1;

class Student
{
	int id;
	String name;
	
	Student()
	{
		
	}
	
	Student(int id, String name)
	{
		this.id = id;
		this.name = name;
	}
	
	void display()
	{
		System.out.println(id + " " + name);
	}
}

public class class_n_object {
	public static void main(String[] args) {
		Student s1 = new Student();
		
		s1.name = "Deepak";
		s1.id = 2;
		
		Student s2 = new Student(2, "Kiran");
		
		s1.display();
		s2.display();
	}
}	

