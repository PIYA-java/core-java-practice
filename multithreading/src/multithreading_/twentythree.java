package multithreading_;

import java.util.ArrayList;

public class twentythree {

	public static void main(String[] args) {
		ArrayList<Employee> arr = new ArrayList<>();

        Thread t1 = new Thread(() -> {

            while(true) {

                arr.add(new Employee(101, "Rahul"));

                System.out.println("Employee added by Thread 1"+arr);

                break;
            }
        });

        Thread t2 = new Thread(() -> {

            while(true) {

                arr.add(new Employee(102, "Priya"));
                System.out.println("Employee added by Thread 2"+arr);

                break;
            }
        });

        t1.start();
        t2.start();
    }
}
	
		class Employee {

		    int id;
		    String name;
			public Object email;

		   public Employee(int i, String string) {
				// TODO Auto-generated constructor stub
			}

		synchronized void Employee(int id, String name) {
		        this.id = id;
		        this.name = name;
		    }

		    public String toString() {
		        return id + " " + name;
		    }
		}

		
		        