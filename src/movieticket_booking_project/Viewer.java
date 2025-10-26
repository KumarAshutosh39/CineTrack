package movieticket_booking_project;

import java.io.Serializable;
import java.util.Random;

public class Viewer implements Serializable {
	private int viewerId;
	private String vewerName;
	private int mobileNumber;
	private String ticketStatus;
	Random r=new Random();
	public Viewer()
	{
		
	}
	public Viewer( String vewerName, int mobileNumber, String ticketStatus) {
		super();
		this.viewerId = r.nextInt(123455);
		this.vewerName = vewerName;
		this.mobileNumber = mobileNumber;
		this.ticketStatus = ticketStatus;
	}
	public int getViewerId() {
		return viewerId;
	}
	public void setViewerId(int viewerId) {
		this.viewerId = viewerId;
	}
	public String getVewerName() {
		return vewerName;
	}
	public void setVewerName(String vewerName) {
		this.vewerName = vewerName;
	}
	public int getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(int mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getTicketStatus() {
		return ticketStatus;
	}
	public void setTicketStatus(String ticketStatus) {
		this.ticketStatus = ticketStatus;
	}
	public Random getR() {
		return r;
	}
	public void setR(Random r) {
		this.r = r;
	}
	public void viewerDetails()
	{
		System.out.println("..............VIEWERS DETAILS...............");
		System.out.println("The viewer id is            :"+getViewerId());
		System.out.println("The viewer name is          :"+getVewerName());
		System.out.println("The viewer mobile number is :"+getMobileNumber());
		System.out.println("The ticket status is        :"+getTicketStatus());
		System.out.println("..............................................");
	}
	

}
