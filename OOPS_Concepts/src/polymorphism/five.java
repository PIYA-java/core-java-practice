package polymorphism;

public class five {

	public static void main(String[] args) {
		login l=new login();
		l.login("Priyanka");
		l.login("Priyanka", "abc123");
		l.login(1188776655,1234);
				

	}

}
class login
{
	void login(String username)
	{
		System.out.println("Login using username");
	}
	void login(String username,String password)
	{
		System.out.println("Login using username and password");
	}
	void login(long mobile,int OTP)
	{
		System.out.println("login using mobile number and OTP");
	}
}