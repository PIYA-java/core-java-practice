package copyinginjava;



public class reference {

	public static void main(String[] args) {
student2 stud=new student2(101,"Priyanka");
		
		student2 stud2=stud;
		System.out.println(stud.name);
		
		stud2.name="Priya";
		
		System.out.println(stud2.name);
		
		System.out.println(stud.name);

	}

}
class student2
{
	int id;
	String name;
	public student2(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
}