package hashcode;
import java.util.TreeSet;
import java.util.Comparator;

public class five {

	public static void main(String[] args) {
		TreeSet<person> p3=new TreeSet<person>(new AgeComparator());
		person p1=new person("Riya",25,55.5);
		person p2=new person("Amit",30,67.5);
		p3.add(p1);
		p3.add(p2);
		
		System.out.println(p3);
		
	}

}
class person
{
	String name;
	int age;
	double weight;
	public person(String name, int age, double weight) {
		super();
		this.name = name;
		this.age = age;
		this.weight = weight;
	}
	@Override
	public String toString() {
		return "person [name=" + name + ", age=" + age + ", weight=" + weight + "]";
	}
	
	
}
class AgeComparator implements Comparator<person>
{
	public int compare(person p1,person p2)
	{
		return Integer.compare(p1.age,p2.age);
	}
}
class NameComparator implements Comparator<person>
{
	public int compare(person p1,person p2)
	{
		return p1.name.compareTo(p2.name);
	}
}
class WeightComparator implements Comparator<person>
{
	public int compare(person p1,person p2)
	{
		return Double.compare(p1.weight,p2.weight);
	}
}
