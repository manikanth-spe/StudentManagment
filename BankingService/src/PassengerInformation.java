
public class PassengerInformation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Passanger p = new Passanger();
		   p.setPassengerName("manikanth");
		   p.setTrainName("Vande Bharat");
		   p.setTrainNumber(1234);
		   p.setSeatNum(20);
		   p.setTime(13);
		   p.setTrainRoute("pune-mumbai");
		   
		   
		   
		   System.out.println( p.getPassengerName());
		   System.out.println(p.getTrainName());
		   System.out.println(p.getTrainNumber());
		   System.out.println(p.getSeatNum());
		   System.out.println(p.getTime());
		   System.out.println(p.getTrainRoute());
		   
		
	}

}




class Passanger{
	
	private String passengerName;
	private int trainNumber;
	private String trainName;
	private int seatNum;
	private int time;
	private String trainRoute;
	public String getPassengerName() {
		return passengerName;
	}
	public void setPassengerName(String passengerName) {
		this.passengerName = passengerName;
	}
	public int getTrainNumber() {
		return trainNumber;
	}
	public void setTrainNumber(int trainNumber) {
		this.trainNumber = trainNumber;
	}
	public String getTrainName() {
		return trainName;
	}
	public void setTrainName(String trainName) {
		this.trainName = trainName;
	}
	public int getSeatNum() {
		return seatNum;
	}
	public void setSeatNum(int seatNum) {
		this.seatNum = seatNum;
	}
	public int getTime() {
		return time;
	}
	public void setTime(int time) {
		this.time = time;
	}
	public String getTrainRoute() {
		return trainRoute;
	}
	public void setTrainRoute(String trainRoute) {
		this.trainRoute = trainRoute;
	}
	
	
}