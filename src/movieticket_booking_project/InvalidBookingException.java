package movieticket_booking_project;

public class InvalidBookingException extends RuntimeException {

	@Override
	public String toString() {
		return getClass()+" :InvalidBookingException []";
	}
	

}
