package multithreading_;

public class twentyone {

	public static void main(String[] args) {
//		Test obj = new Test();
//
//        Thread t1 = new Thread(() -> obj.checkEvenOdd(10));
//        Thread t2 = new Thread(() -> obj.checkEvenOdd(15));
//
//        t1.start();
//        t2.start();
//    }
//}
//	
//		class Test {
//
//		    synchronized void checkEvenOdd(int n) {
//
//		        if(n % 2 == 0) {
//		            System.out.println(n + " is Even");
//		        }
//		        else {
//		            System.out.println(n + " is Odd");
//		        }
//		    }}
		
//		 Test obj = new Test();
//
//	        Thread t1 = new Thread(() -> obj.calculate(2));
//	        Thread t2 = new Thread(() -> obj.calculate(5));
//
//	        t1.start();
//	        t2.start();
//	    }
//	}
//		
//		class Test {
//
//		    void calculate(int n) {
//
//		        System.out.println("Calculation started");
//
//		        synchronized(this) {
//
//		            for(int i = 1; i <= 5; i++) {
//		                System.out.println(n + " * " + i + " = " + (n * i));
//		            }
//		        }
//
//		        System.out.println("Calculation completed");
//		    }
//
//		}
		
		Test obj1 = new Test();
        Test obj2 = new Test();

        Thread t1 = new Thread(() -> obj1.addition(10, 20));
        Thread t2 = new Thread(() -> obj2.addition(30, 40));

        t1.start();
        t2.start();
    }
}

		class Test {

		    void addition(int a, int b) {

		        synchronized(Test.class) {

		            int sum = a + b;

		            System.out.println("Addition: " + sum);
		        }
		    }

		}

		        
		       

		    
		        