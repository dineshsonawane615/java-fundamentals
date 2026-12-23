package collectrions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class _01Array_ListOne {
    public static void main(String[] args) {

        List<String> list = new ArrayList();
        System.out.println(list.getClass() .getName());

        List<String> list1 = Arrays.asList("a", "b", "c");
        System.out.println(list1.getClass() .getName());
        list1.set(0,"d");
        System.out.println(list1.get(1));

        String[] array = {"A", "B", "C"};
        List<String> list2 = Arrays.asList(array);
        System.out.println(list2.getClass() .getName());

        List<String> list4 = new ArrayList<>(list2);
        list4.add("E");
        System.out.println(list4);

//        List<Integer> list3  = List.of(1,2,3,4);
//        list3.set(1,33);


        /*ArrayList<Integer> list = new ArrayList<>();
        list.add(1); // 0
        list.add(2); // 1
        list.add(30); // 2

        list.remove(Integer.valueOf(1));
        System.out.println(list);

        System.out.println(list.get(2));
        System.out.println(list.size());

        for (int i=0; i<list.size(); i++){
            System.out.println(list.get(i));
        }

        for(int x: list){
            System.out.println(x);
        }

        System.out.println(list.contains(2));
        System.out.println(list.contains(20));

        list.remove(2);

        list.add(1, 50);
        for(int x: list){
            System.out.println(x);
        }

        list.set(2,60);
        System.out.println(list);*/

    }
}
