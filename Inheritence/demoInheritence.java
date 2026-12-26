package Inheritence;
class A1{
	void run() {
		System.out.println("running");
	}
}
class B1 extends A1{
	void stop() {
		System.out.println("stopping");
	}
}
public class demoInheritence {
	public static void main(String[] args) {
		B1 b=new B1();
		b.run();
		b.stop();
	}

}
