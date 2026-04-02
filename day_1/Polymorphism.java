package day_1;
class MathOperations
{
	int add(int a, int b)
	{
		return a+b;
	}
	
	int add(int a, int b, int c)
	{
		return a+b+c;
	}
	
	int multiply(int a, int b)
	{
		return a*b;
	}
	
	int multiply(int a, int b, int c)
	{
		return a * b * c;
	}
}


public class Polymorphism {

	public static void main(String[] args) {
		MathOperations math = new MathOperations();
		
		System.out.println(math.add(1,2));
		System.out.println(math.add(3,9,4));
		
		System.out.println(math.multiply(98, 78));
		System.out.println(math.multiply(87, 98, 99));
	}
}
