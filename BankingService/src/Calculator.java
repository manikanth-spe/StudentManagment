
public class Calculator {

	public static void main(String[] args) {

		Calculator c = new Calculator();
		c.add(10, 20);
		
		System.out.println(c.add(10,2));

	}

	int add(int a, int b) {

		return a + b;
	}
}
