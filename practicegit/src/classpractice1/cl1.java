package classpractice1;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.IntStream;

public class cl1 {

	public static void main(String[] args) {
		 List<Integer> list1 = List.of(10, 15, 20, 25);

	        List<List<Integer>> list2 = List.of(
	            List.of(10, 15, 20),
	            List.of(25, 30, 35)
	        );

	        List<List<List<Integer>>> list3 = List.of(
	            List.of(
	                List.of(10, 15, 20),
	                List.of(25, 30, 35)
	            ),
	            List.of(
	                List.of(40, 45, 50),
	                List.of(55, 60, 65)
	            )
	        );
	        System.out.println(list1);
	        System.out.println(list2);
	        System.out.println(list3);

	        Even1D e1 = new Even1D();
	        Even2D e2 = new Even2D();
	        Even3D e3 = new Even3D();

	        System.out.println("1D Even Numbers:");
	        e1.accept(list1);

	        System.out.println("2D Even Numbers:");
	        e2.accept(list2);

	        System.out.println("3D Even Numbers:");
	        e3.accept(list3);
	    }
}

	
		
		// 1D Consumer
		class Even1D implements Consumer<List<Integer>> {

		    public void accept(List<Integer> list) {
		        for (int i = 0; i < list.size(); i++) {
		            if (list.get(i) % 2 == 0) {
		                System.out.println(list.get(i));
		            }
		        }
		    }
		}

		// 2D Consumer
		class Even2D implements Consumer<List<List<Integer>>> {

		    public void accept(List<List<Integer>> list) {
		        Even1D e = new Even1D();

		        for (int i = 0; i < list.size(); i++) {
		            e.accept(list.get(i));
		        }
		    }
		}

		// 3D Consumer
		class Even3D implements Consumer<List<List<List<Integer>>>> {

		    public void accept(List<List<List<Integer>>> list) {
		        Even2D e = new Even2D();

		        for (int i = 0; i < list.size(); i++) {
		            e.accept(list.get(i));
		        }
		    }
		}

		