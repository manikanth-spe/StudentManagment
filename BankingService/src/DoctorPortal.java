

public class DoctorPortal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Doctor d= new Doctor();
		d.setName("manikanth");
		d.setEducation("mbbs");
        d.setAge(40);
        d.setMarks(70);
        
        
        
        
        DoctorWeb  dw = new DoctorWeb();
        dw.addDocotr(d);
	}

}


class DoctorWeb{
	
	void addDocotr(Doctor d) {
		
		
		if(d.getAge()>28) {
			
			System.out.println("you are elgible");
		}
		else {
			
		
			System.out.println("you are not elgible");
	
		}
	}
}


class Doctor{
	
	private String name;
	private String education;
	private int  age;

	private int  marks;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEducation() {
		return education;
	}

	public void setEducation(String education) {
		this.education = education;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	
}