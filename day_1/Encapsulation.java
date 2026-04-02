package day_1;

class Student2
{
	private String name;
	private int marks;
	
	public void setName(String name)
	{
		this.name = name;
	}
	
	public String getName()
	{
		return name;
	}
	
	public void setMarks(int marks)
	{
		this.marks = marks;
	}
	
	public int getMarks()
	{
		return marks;
	}
	
}
public class Encapsulation {
	
	
	public static void main(String[] args) {
		Student2 s1 = new Student2();
		
		s1.setName("Deepak");
		System.out.println(s1.getName());
		
		s1.setMarks(98);
		System.out.println(s1.getMarks());
	}
}
