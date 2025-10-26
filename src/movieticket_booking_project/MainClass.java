package movieticket_booking_project;

import java.util.Scanner;

public class MainClass {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		MovieBookingSystemClass m=new MovieBookingSystemClass();
		Movie m1=new Movie();
		boolean bool=true;
		while(bool)
		{
			System.out.println("Enter the your choice.\n 1.Add Movies.\n 2.Show Movies.\n 3.Add viewers.\n 4.Show viewers.\n 5.Book Ticket.\n 6.Cancel Ticket.\n 7.Check Ticket Status.\n 8.Exit");
			int choice=s.nextInt();
			switch (choice) {
			case 1: {
					System.out.println("Enter the movie name");
					String name=s.next();
					System.out.println("Enter the theater name");
					String theaterName=s.next();
					System.out.println("Enter the total seats");
					int totalSeats=s.nextInt();
					m.addMovie(new Movie(name,theaterName,totalSeats,totalSeats));
			}
			break;
			case 2: {
				 m.showAllMovies();
				
				
				
				
			}
			break;
			case 3: {
				System.out.println("Enter the viewer name");
				String name=s.next();
				System.out.println("Enter thw mobile number");
				int phno=s.nextInt();
				String status="not booked";
				m.addViewers(new Viewer(name,phno,status));
				
		       
			}
			break;
			case 4: {
				  m.showViewers();
				
			}
			break;
			case 5: {
		         
				System.out.println("Enter viewer id");
				int viewerId=s.nextInt();
				System.out.println("Enter the movie id");
				int movieId=s.nextInt();
				System.out.println("Enter the of seats wanted");
				int seats=s.nextInt();
				m.bookTicket(viewerId, movieId,seats);
				
				
			}
			break;
			case 6: {
				System.out.println("Enter the ticket id");
				int id=s.nextInt();
				m.cancelTicketByViewerId(id);
			}
			break;
			case 7:{
				System.out.println("Enter the ticket id");
				int id=s.nextInt();
				m.checkTicketStatus(id);
			}
			break;
			case 8: {
				bool=false;
			}
			break;
			default:
				System.out.println("Enter thevalid choice");
			}
		}
	}

}
