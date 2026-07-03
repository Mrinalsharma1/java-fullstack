package adv_java;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CollectionHashmapex {
    public static void main(String[] args) {
        //create a map
        Map<Integer,String> map = new HashMap<>();

        //put the value
        map.put(1,"A");
        map.put(2,"B");
        map.put(3,"C");

        //put duplicate key (overwrite)
        map.put(2, "x");

        //get value
        System.out.println(map.get(2));

        //check value inside map
        System.out.println(map.containsKey(1));
        System.out.println(map.containsValue("X"));

        //remove
        map.remove(3);

        //size
        System.out.println(map.size());

        //iterate the map
        for(Map.Entry<Integer,String> entry : map.entrySet()){
            System.out.println(entry.getKey()+ " "+entry.getValue());
        }

        //iterate the key
        for(Integer key : map.keySet()){
            System.out.println(key);
        }

        //iterate the value
        for(String value: map.values()){
            System.out.println(value);
        }

        //clear
        map.clear();

    }
}
