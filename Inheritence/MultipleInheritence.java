package Inheritence;
class A2{
	void run() {
		System.out.println("stopped");
	}
}
class B2 extends A2{
	void stop() {
		System.out.println("stopped");
	}
}
class C1 extends B2{
	void dance() {
		System.out.println("dancing");
	}
}
public class MultipleInheritence {
public static void main(String[] args) {
	C1 c=new C1();
	c.run();
	c.stop();
	c.dance();
}
}
