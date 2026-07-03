package adv_java;

import java.util.ArrayList;
import java.util.List;

public class CollectionsEx {
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>();
//        add element
        arr.add(3);
        arr.add(4);

//        get element at index
        arr.add(1,10);

        //get element
        System.out.println(arr.get(2));

//        update element
        arr.set(2,33);
        //remove element
        arr.remove(2);

        //check the size
        System.out.println(arr.size());

        //iterate the list
        for(Integer n : arr){
            System.out.println(n);
        }

        //clear the list
        arr.clear();

    }
}
