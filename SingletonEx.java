package adv_java;

class Singleton{
    private static volatile Singleton instance;

    private Singleton(){};

    public static Singleton getInstance() {
        if (instance==null){
            synchronized (Singleton.class){
                if(instance==null){
                    instance = new Singleton();
                    System.out.println("object create");
                }
            }
        }
    return instance;
    }
}
public class SingletonEx {
    public static void main(String[] args) {
        System.out.println(Singleton.getInstance()==null);

    }
}
