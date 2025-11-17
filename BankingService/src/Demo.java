
public class Demo {
public static void main(String[] args) {
	Parent p = new Child("mani");
	p.run();
}
}


 abstract class Parent{
	
private String name;
public Parent(String name) {
	this.name=name;
}
public void run() {
	System.out.println(name);
}
}
 
 class Child extends Parent{

	public Child(String name) {
		super(name);
		// TODO Auto-generated constructor stub
	}

	public void print() {
		System.out.println("hi");
	}
	

	}
	 
 