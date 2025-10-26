package movieticket_booking_project;

import java.io.Serializable;
import java.util.Random;

public class Movie implements Serializable
{
	private String movieName;
	private int movieId;
	private String theaterName;
	private int totalSeats;
	private int availableSeats;
	Random r=new Random();
	public Movie()
	{
		
	}
	public Movie(String movieName,  String theaterName, int totalSeats, int availableSeats) {
		super();
		this.movieName = movieName;
		this.movieId =r.nextInt(123456);
		this.theaterName = theaterName;
		this.totalSeats = totalSeats;
		this.availableSeats = availableSeats;
	}
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public int getMovieId() {
		return movieId;
	}
	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}
	public String getTheaterName() {
		return theaterName;
	}
	public void setTheaterName(String theaterName) {
		this.theaterName = theaterName;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	public int getAvailableSeats() {
		return availableSeats;
	}
	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}
	public Random getR() {
		return r;
	}
	public void setR(Random r) {
		this.r = r;
	}
	public void bookSeat(int noOfSeats)
	{
		if(noOfSeats<=getAvailableSeats())
		{
		int availableSeats=getAvailableSeats()-noOfSeats;
		setAvailableSeats(availableSeats);
		System.out.println("seat booked succes fully");
		}
		else
		{
			throw new SeatsUnAvailableException();
		}
		
	}
	public void cancelSeat()
	{
		int availableSeats=getAvailableSeats()+1;
		setAvailableSeats(availableSeats);
	}
	
	public void movieDetails()
	{
		System.out.println(".............THE MOVIE DETAILS.............");
		System.out.println("The movie id is              :"+getMovieId());
		System.out.println("The movie nams is            :"+getMovieName());
		System.out.println("The theater name is          :"+getTheaterName());
		System.out.println("The total no of seats are    :"+getTotalSeats());
		System.out.println("The available seats are      :"+getAvailableSeats());
		System.out.println(".............................................");
	}
	

}
