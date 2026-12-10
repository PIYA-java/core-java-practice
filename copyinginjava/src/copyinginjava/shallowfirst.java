package copyinginjava;

public class shallowfirst {

	public static void main(String[] args) throws CloneNotSupportedException {
		address add=new address("Dharashiv","Maharashtra",413501,"Balaji Road","7656545654");
		student stud=new student(101,"Priyanka",add);
		
		System.out.println(stud.name);
		System.out.println(stud.add.pincode);
		
		student stud2=(student)stud.clone();	
		System.out.println("--------------");
		System.out.println(stud.add.pincode);
		System.out.println(stud2.add.pincode);
		System.out.println("-----------------");
		stud2.name="Priya";
		System.out.println("stud :"+stud.name);
		System.out.println("stud2 :"+stud2.name);
		
		stud2.add.pincode=6666666;
		System.out.println("-----------------");
		System.out.println("stud pincode :"+stud.add.pincode);
		System.out.println("stud2 pincode :"+stud2.add.pincode);
			}

}
class student implements Cloneable
{
	int id;
	String name;
	address add;
	public student(int id, String name, address add) {
		super();
		this.id = id;
		this.name = name;
		this.add = add;
	}
//	@Override
//	public String toString() {
//		return "student [id=" + id + ", name=" + name + ", add=" + add + "]";
//	}
	public Object clone() throws CloneNotSupportedException
	{
		student stud3=(student)super.clone();
		stud3.add=(address)this.add.clone();
		return stud3;
		//return super.clone();
	}
	
	
}
class address implements Cloneable
{
	String city;
	String state;
	int pincode;
	String locality;
	String mobile;
	
//	@Override
//	public String toString() {
//		return "address [city=" + city + ", state=" + state + ", pincode=" + pincode + ", locality=" + locality
//				+ ", mobile=" + mobile + "]";
//	}

	public address(String city, String state, int pincode, String locality, String mobile) {
		super();
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.locality = locality;
		this.mobile = mobile;
	}
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
	
}