package adv_java;

abstract class Animal{
    abstract void sound(); //abstract method

    void sleep(){
        System.out.println("Animal is sleeping");
    }
}

class Dog extends Animal{

    @Override
    void sound() {
        System.out.println("Barking");
    }
}

public class AbstractEx {
    public static void main(String[] args) {
      Animal obj = new Dog();
      obj.sound();
      obj.sleep();

    }
}

//Abstract class -> when classes share the common behavior state
//interface -> when you define a contract(what to do, not how)


