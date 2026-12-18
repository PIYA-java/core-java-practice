package hashcode;
import java.util.TreeSet;

public class fourth {

	public static void main(String[] args) {
		
		TreeSet<Teachers>tree=new TreeSet<Teachers>();
		
		Teachers first=new Teachers("mahesh",27);
		Teachers second=new Teachers("adarsh",29);
		Teachers third=new Teachers("devashree",25);
		Teachers forth=new Teachers("alish",29);
		
		tree.add(first);
		tree.add(second);
		tree.add(third);
		tree.add(forth);
		
		System.out.println(tree);
	}

}
class Teachers implements Comparable<Teachers>
{
	String name;
	int age;
	public Teachers(String name,int age)
	{
		super();
		this.name=name;
		this.age=age;
		
	}
	public String toString()
	{
		
		return this.name+":"+this.age;
	}
	public int compareTo(Teachers o)
	{
		//return Integer.compare(o.age,this.age);
		//return this.name.compareToIgnoreCase(o.name);
		return Integer.compare(this.name.length(), o.name.length());
	}
}
