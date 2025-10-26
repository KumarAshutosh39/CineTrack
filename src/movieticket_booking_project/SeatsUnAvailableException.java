package movieticket_booking_project;

public class SeatsUnAvailableException extends RuntimeException {
	public String toString()
	{
		return getClass()+" :Seats are not available ";
	}

}
