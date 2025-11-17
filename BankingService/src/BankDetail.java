
public class BankDetail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Bank b= new Bank();
		b.bankName="s.b.i";
		b.branch= "pune";
		b.accountHolderName="manikanth";
		b.accountType= "saving";
		b.ifscCode= "abcde";
		b.balance= 1000000;
		
		
		System.out.println(b.bankName);
		System.out.println(b.branch);
		System.out.println(b.accountHolderName);
		System.out.println(b.accountType);
		System.out.println(b.ifscCode);
		System.out.println(b.balance);
		
	}

}


class Bank{
	
	String bankName;
	String branch;
	String accountHolderName;
	String accountType;
	String ifscCode;
	int    balance;
	
}