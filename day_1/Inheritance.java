package day_1;

class Animal
{
	void sound()
	{
		System.out.println("Animal makes Sound");
	}
}

class dog extends Animal
{
	void bark()
	{
		System.out.println("Dog barks");
	}
}

class Cat extends Animal
{
	void meow()
	{
		System.out.println("Cat meaons");
	}
}

public class Inheritance {
	public static void main(String[] args) {
		dog d = new dog();
		d.sound();
		d.bark();
		
		Cat c = new Cat();
		c.sound();
		c.meow();
	}
}
