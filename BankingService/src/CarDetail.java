
public class CarDetail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Car c= new Car();
		c.setName("Range Rover");
		c.setModel("bs6");
		c.setPrice(1000000);
		c.setColour("black");
		c.setYear(2025);
		
		
		System.out.println(c.getName());
        System.out.println(c.getModel());
        System.out.println(c.getPrice());
        System.out.println(c.getColour());
        System.out.println(c.getYear());
		
	
	
	}

}


class Car{
	
	private String name;
	private String model;
	private int price;
	private String colour;
	private int year;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getColour() {
		return colour;
	}
	public void setColour(String colour) {
		this.colour = colour;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	
	
}