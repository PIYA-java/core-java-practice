package variablesInJava;

public class eight {

	public static void main(String[] args) {
		//variable+method
int x=10;
student3 stud=new student3();
stud.display();
int result=stud.getAge();
System.out.println("Age :"+result);
stud.showName("Rahul");
student3.showCollege();
int n=student3.getNumber();
System.out.println("Number :"+n);
System.out.println("Local x="+x);

	}

}
class student3
{
	String name="Priyanka";
	int age=35;
	static String colg="ABC college";
	void display()
	{
		int marks=80;
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
		System.out.println("Marks :"+marks);
		System.out.println("College :"+colg);
	}
	public void showName() {
		// TODO Auto-generated method stub
		
	}
	public int getAge() {
		int a=age;
		return a;
	}
	public void showName(String n)
	{
		System.out.println("Student Name :"+n);
	}
	static void showCollege()
	{
		System.out.println("College :"+colg);
	}
	static int getNumber()
	{
		int number=100;
		return number;
	}
	
}