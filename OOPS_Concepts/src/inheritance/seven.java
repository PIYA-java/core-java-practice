package inheritance;

public class seven {

	public static void main(String[] args) {
		animal3 a=new animal3();
		a.sound();
	}
}
		class animal3
		{
			void sound()
			{
				System.out.println("animal makes sound");
			}
			}
			
			class dog3 extends animal3
			{
				void sound()
				{
					System.out.println("dog barks");
				}
			}