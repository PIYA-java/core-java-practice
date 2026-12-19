package practicegit1;

import java.util.Comparator;
import java.util.TreeMap;

public class p1 {

	public static void main(String[] args) {
		 TreeMap<Employees, String> employees =
		            new TreeMap<Employees,String>();

		        employees.put(new Employees(101, "Amit", 45000), "HR");
		        employees.put(new Employees(102, "Neha", 60000),"Manager");
		        employees.put(new Employees(103, "Raj", 35000),"IT");
		        employees.put(new Employees(104, "Pooja", 75000),"IT");

		        System.out.println(employees);
		    }
		}
	
		class Employees {
		    int id;
		    String name;
		    double salary;

		    Employees(int id, String name, double salary) {
		        this.id = id;
		        this.name = name;
		        this.salary = salary;
		    }

		    public String toString() {
		        return id + " " + name + " " + salary;
		    }
		}

		
		abstract class SalaryComparator implements Comparator<Employees> {

		    public int compare(Employees e1, Employees e2) {
		        return Double.compare(e2.salary, e1.salary);
		    }
		}

		