package multithreading_;

import java.util.ArrayList;

public class twentysix {

	public static void main(String[] args) {
		
		Theatre2 t = new Theatre2();

        Thread producer = new Thread(() -> {

            while (true) {

                try {
					t.signup("Rahul", "Gold Class");
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

                try {
					t.signup("Priya", "Silver Class");
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

                break;
            }
        });

        Thread consumer = new Thread(() -> {

            while (true) {

                try {
					t.bookticket();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

                try {
					t.bookticket();
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

                break;
            }
        });

        producer.start();
        consumer.start();

        System.out.println("Main thread is running");

    }
}


		class Theatre2{

		    ArrayList<String> arr = new ArrayList<>();

		    int seats = 30;

		    // Producer method
		    public synchronized void signup(String name, String email) throws InterruptedException {

		        while (arr.size() >= 30) {

		           
		                System.out.println("Theatre is full... Producer waiting");
		                wait();
		           
		        }

		        System.out.println("Signup successful: " + name);

		        arr.add(name + " - " + email);

		        System.out.println("Producing user details");

		        notify();
		    }

		    // Consumer method
		    public synchronized void bookticket() throws InterruptedException {

		        while (arr.isEmpty()) {

		            
		                System.out.println("No user available... Consumer waiting");
		                wait();
		           		        }

		        String user = arr.remove(0);

		        if (seats > 0) {

		            seats--;

		            System.out.println("Booking ticket for: " + user);

		            System.out.println("Ticket booked successfully");

		            System.out.println("Remaining seats: " + seats);
		        }

		        notify();
		    }
		}

	