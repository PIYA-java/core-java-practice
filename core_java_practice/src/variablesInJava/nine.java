package variablesInJava;

public class nine {

	public static void main(String[] args) {
		//variable+method
		int x=50;
		employee1 e=new employee1();
		e.display();
		int a=e.getId();
		System.out.println("ID :"+a);
		e.showDepartment("IT");
		employee1.showCompany();
		int b=employee1.getNumber();
		System.out.println("Number :"+b);
		System.out.println("Local x="+x);

			}

		}
		class employee1
		{
			String name="Priyanka";
			int id=101;
			static String company="ABC";
			void display()
			{
				int salary=30000;
				System.out.println("Name :"+name);
				System.out.println("ID :"+id);
				System.out.println("Salary :"+salary);
				System.out.println("Company :"+company);
			}
			public int getId() {
				//int a=id;
				return id;
			}
			public int getAge() {
								return id;
			}
			public void showDepartment(String department)
			{
				System.out.println("Department :"+department);
			}
			static void showCompany()
			{
				System.out.println("Company :"+company);
			}
			static int getNumber()
			{
				int number=10;
				return number;
			}
			
		}