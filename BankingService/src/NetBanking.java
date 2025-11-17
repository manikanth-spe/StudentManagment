
public class NetBanking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Customer c= new Customer();
		         c.setAddress("pune");
		         c.setName("mani");
		         c.setAdhar("qwe");
		         
		         Banking b= new Banking();
		         b.openAcc(c);
		         
		         System.out.println(b.openAcc(c));
	}

}

class Banking{
	
	public String  openAcc(Customer c) {
		
	return "account open "+ c.getName();
		//System.out.println("hello "+ c.getName());
	}
}



 class Customer{
	
	private String name;
	private String address;
	private String adhar;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getAdhar() {
		return adhar;
	}
	public void setAdhar(String adhar) {
		this.adhar = adhar;
	}
}