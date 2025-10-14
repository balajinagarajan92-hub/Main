package abstract_classdemo;

abstract class  teacher
{
	abstract void study();
		
}
	

class Hm extends teacher
{
void study()
{
	System.out.println("ggggg");
		
}	
}
class PT extends teacher
{
void study() 
{
		System.out.println("fgjjjjj");
		
}
	
	
}


public class student 
{

public static void main(String[] args)
{
		
teacher t1 =new Hm();

t1.study();

teacher t2 =new PT();
t2.study();
	
}
	
}
