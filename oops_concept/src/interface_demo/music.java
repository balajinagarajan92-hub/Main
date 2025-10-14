package interface_demo;

interface PLayable
{
	String balaji="police";  ///final static
	   void speed();
	   
}

class keyboard implements PLayable
{

	public void speed() {
		System.out.println("key.....playing");	
	}
	
}

class Piona implements PLayable{

	
	public void speed() {
		System.out.println("piona ....playing");
		
	}
	
	
}


public class music {

	public static void main(String[] args) 
	{
	
	PLayable key = new keyboard();
	key.speed();
	System.out.println(PLayable.balaji);
	PLayable pi =new Piona();
	pi.speed();

	}

}
