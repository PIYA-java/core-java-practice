package copyinginjava;



public class shallow {

	public static void main(String[] args) throws CloneNotSupportedException {
		

student1 stud=new student1(101,"Priyanka");
		
		System.out.println(stud.name);
		
		student1 stud2=(student1)stud.clone();
		
		stud2.name="priya";
		
		System.out.println(stud2.name);
		
		System.out.println(stud.name);

	}

}
class student1 implements Cloneable
{
	String name;
	public student1(int id, String name) {
		System.out.println("***********");
		this.name = name;
	}
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	

}

