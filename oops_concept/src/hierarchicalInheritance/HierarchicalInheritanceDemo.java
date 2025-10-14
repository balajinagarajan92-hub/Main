package hierarchicalInheritance;

class Animal {
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    
    void makeSound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal {
    
    void makeSound() {
        System.out.println("Meow");
    }
}

public class HierarchicalInheritanceDemo {
    public static void main(String[] args) {
        Animal myDog = new Dog();  
        System.out.print("Dog: ");
        myDog.makeSound();
        
        Animal myCat = new Cat(); 
        System.out.print("Cat: ");
        myCat.makeSound();
    }
}