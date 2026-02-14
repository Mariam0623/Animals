class Animal {
    String name;
    int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public void makeSound() {
        System.out.println(" Animal Sound");
    }

    public void displayInfo() {
        System.out.println("Name: " + name + "Age: " + age );
    }
}
class Dog extends Animal {
    String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }
    public void makeSound() {
        System.out.println("Woof! Woof! Woof!");
    }


}
class Cat extends Animal {
    String indoor;

    public Cat(String name, int age, String indoor) {
        super(name, age);
        this.indoor = indoor;
    }
    public void makeSound() {
        System.out.println("Meowww! Meowww!");
    }
}
public class Main {
    public static void main(String[] args) {
        Dog myDog = new Dog("bluey",4,"Bulldog");
        Cat myCat = new Cat("Minnie",3,"yes");

        myDog.displayInfo();
        myDog.makeSound();
        myCat.displayInfo();
        myCat.makeSound();

    }
}