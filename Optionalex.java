package adv_java;

import java.util.Optional;

public class Optionalex {
    public static void main(String[] args) {
//        String name = getName();
//        if(name != null){
//            System.out.println(name.length());
//        }
//        Optional<String> name = Optional.ofNullable(getName());
//        name.ifPresent(n -> System.out.println(n.length()));
//

        Optional<String> opt1 = Optional.of("sam"); // value must not be null
        Optional<String> opt2 = Optional.ofNullable(null); // can be null
        Optional<String> opt3 = Optional.empty(); // empty optional

        if(opt1.isPresent()) System.out.println(opt1.get());
        String name = opt2.orElse("default value");
        System.out.println(name);



    }
}


// Optional - it's container object which is introduced in java8 to handle null pointer and null value
// suppose i want to get the data of one student where the id is 4
//select * from std where id=4;