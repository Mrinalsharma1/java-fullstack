package adv_java;

interface Shape{
    void drwa();
}

class Circle implements Shape{
    @Override
    public void drwa() {
        System.out.println("Circle");
    }
}
class Rectangle implements Shape{

    @Override
    public void drwa() {
        System.out.println("Rectangle");
    }
}

class Factoryex{
    public static Shape getShape(String type){
        if(type.equals("Circle")) return new Circle();
        if(type.equals("Rectangle")) return new Rectangle();
        return null;
    }
}

public class FactoryDesignEx {
    public static void main(String[] args) {

    }
}
