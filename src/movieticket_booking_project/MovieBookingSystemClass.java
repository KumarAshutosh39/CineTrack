package movieticket_booking_project;

import java.util.ArrayList;
import java.util.Iterator;

public class MovieBookingSystemClass {

    Movie m1=new Movie();
	public ArrayList<Movie> movies=new ArrayList<Movie>();
	public ArrayList<Viewer> viewers=new ArrayList<Viewer>();
	public void addMovie(Movie m)
	{
	  movies.add(m);
	  System.out.println("Movies added succes fully"); 
	}
	public  void availableMovies()
	{
		for(Movie m:movies)
		{
			System.out.println(m.getMovieName());
			
		}
	}
	public void addViewers(Viewer v)
	{
		viewers.add(v);
		System.out.println("viewers added succes fully");
	}
	public void bookTicket(int viewerId,int movieId,int seats)
	{ if(movies.isEmpty())
	{
		System.out.println("Movies are not added yet");
	}
	else
	{
		boolean bool=false;
		for(Movie m:movies)
		{
		   if(	m.getMovieId()==movieId)
		   {
			   System.out.println("The ticket is booked for: "+m.getMovieName()+" succesful");
			   bool=true;
		   }
			
		}
		if(bool=false)
		{
			System.out.println("You entered invalid Movie id");
		}
		for(Viewer v1:viewers)
		{
		   if(v1.getViewerId()==viewerId)
		   {
			   v1.setTicketStatus("Booked");
		   }
			
		}
		
		m1.bookSeat(seats);
	}
		
	}
	public void showAllMovies()
	{
		if(!(movies.isEmpty()))
		{
		for(Movie m:movies)
		{
			System.out.println(".............THE MOVIE DETAILS.............");
		System.out.println("The movie id is              :"+m.getMovieId());
		System.out.println("The movie nams is            :"+m.getMovieName());
		System.out.println("The theater name is          :"+m.getTheaterName());
		System.out.println("The total no of seats are    :"+m.getTotalSeats());
		System.out.println("The available seats are      :"+m.getAvailableSeats());
		System.out.println(".............................................");
		}
		}
		else
		{
			System.err.println("Movies are not added yet.............");
		}
	}
    public void showViewers()
    {
    	if(!(viewers.isEmpty()))
		{
		for(Viewer v:viewers)
		{
			System.out.println(".............THE VIEWERS DETAILS.............");
			System.out.println("..............VIEWERS DETAILS...............");
			System.out.println("The viewer id is            :"+v.getViewerId());
			System.out.println("The viewer name is          :"+v.getVewerName());
			System.out.println("The viewer mobile number is :"+v.getMobileNumber());
			System.out.println("The ticket status is        :"+v.getTicketStatus());
			System.out.println("..............................................");
		}
		}
		else
		{
			System.err.println("Movies are not added yet.............");
		}
    }
	public void cancelTicketByViewerId(int viewerId)
	{
		boolean bool=false;
		Iterator<Viewer> itr=viewers.iterator();
		while(itr.hasNext()) {
			Viewer v1=itr.next();
			if(v1.getViewerId()==viewerId)
			{
				itr.remove();
				bool=true;
			}
		}
		if(bool)
		{
			System.out.println("Ticket cancalation succesfull ");
		}
		else
		{
			throw new InvalidBookingException();
		}
		
	}
	public void checkTicketStatus(int viewerId)
	{
		boolean bool=false;
		for(Viewer v:viewers)
		{
		   if(v.getViewerId()==viewerId)
		   {
			   System.out.println("The Ticket Status is: "+v.getTicketStatus());
			   bool=true;
		   }
		}
		if(bool=false)
		{
			System.out.println("The ticket is not booked");
		}
	}
	

}
