package collectrions;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) {
        Vector<Integer> v = new Vector<>(5,3);
        System.out.println(v.capacity());
        v.add(1);
        v.add(1);
        v.add(1);
        v.add(1);
        v.add(1);
        System.out.println(v.capacity());
        v.add(1);
        v.add(1);
        System.out.println(v.capacity());
        v.add(1);
        System.out.println(v.capacity());

        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        Vector<Integer> v2 = new Vector<>(Arrays.asList(2,3,4));
        System.out.println(v2);

        for (int i = 0; i < v2.size(); i++) {
            System.out.println(v2.get(i));
        }
        v2.clear();
        System.out.println(v2);



    }
}
