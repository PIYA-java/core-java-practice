package variablesInJava;

public class five {

	public static void main(String[] args) {
		student1 s=new student1();
		s.display();
			}

		}
		class student1
		{
			String name="Priya";
			static String clg="ABC College";
			void display()
			{
				int age=35;
				System.out.println("Name :"+name);
				System.out.println("Age :"+age);
				System.out.println("College :"+clg);
			}
		}