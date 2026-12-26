package Inheritence;
abstract class Animal{
	abstract void sound();
void eat() {
	System.out.println("Animal is eating");
}
}
class Dog extends Animal{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
}
class cat extends Animal{
	@Override
	void sound() {
		System.out.println("cat meows");
	}
}
public class Abstraction {
	public static void main(String[] args) {
		Dog a=new Dog();
		a.sound();
		cat c=new cat();
		c.sound();
	}

}
