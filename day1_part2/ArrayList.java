package day1_part2;

public class ArrayList {
	public static void main(String[] args) {
		java.util.ArrayList<String> s1 = new java.util.ArrayList<String>();
		
		s1.add("Deepak");
		s1.add("Chanchal");
		
		for(String name : s1)
		{
			System.out.println(name);
		}
	}
}
