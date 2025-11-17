
public class EmployeeDetail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Employee e= new Employee();
		         e.name="manikanth";
		         e.department="design";
		         e.email  = "mani@gmail.com";
		         e.id = 1;
		         e.phNo= 123456789;
		         e.designation= "senior designer";
		     
		         EmployeeManagement em= new EmployeeManagement();
		         em.addEmployee(e);
		         
		         
		         System.out.println( em.addEmployee(e));
		         System.out.println(e.name="manikanth");
		         System.out.println( e.department="design");
		         System.out.println(  e.email  = "mani@gmail.com");
		         System.out.println(   e.id = 1);
		         System.out.println( e.phNo= 123456789);
		         System.out.println( e.designation= "senior designer");
		         
	}
	
		         
}

class EmployeeManagement{
	String addEmployee(Employee e) {
		
		return "employee name added on company " ;
	}
}





class Employee{
	String name;
	String department;
	String email;
	int  id;
	int phNo;
	String designation;
}