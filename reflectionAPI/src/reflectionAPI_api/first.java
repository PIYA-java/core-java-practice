package reflectionAPI_api;

import java.lang.reflect.Constructor;

public class first {

	public static void main(String[] args) throws ClassNotFoundException {
		  Class<?> c = Class.forName("reflectionAPI_api.Product");

	       
	        Constructor<?>[] constructors =
	                c.getDeclaredConstructors();

	       
	        for (int i=0;i<constructors.length;i++) {
	            System.out.println(constructors[i]);
	           
	        }
	        System.out.println(constructors.length);
	    }
	}


	
		class Product {
		    int id;
		    String name;

		    
		    Product() 
		    {
		    }

		   		    Product(int id, String name)
		   		    {
		        this.id = id;
		        this.name = name;
		    }

		    		     Product(String name)
		    		     {
		        this.name = name;
		    }
		}

		