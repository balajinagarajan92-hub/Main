package singleInheritance;

class Person 
{
    String name;
    int age;

    Person(String name, int age) 
    {
        this.name = name;
        this.age = age;
    }

    void displayInfo()
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Employee extends Person
{
    int employeeId;

    Employee(String name, int age, int employeeId)
    {
    	
        super(name, age);
        this.employeeId = employeeId;
    }

    void displayEmployeeInfo()
    {
        super.displayInfo();
        System.out.println("Employee ID: " + employeeId);
    }
}


public class SingleInheritanceDemo 
{

	public static void main(String[] args) {
		
		Employee emp = new Employee("Arun", 25, 101);
        emp.displayEmployeeInfo();
	}

}
