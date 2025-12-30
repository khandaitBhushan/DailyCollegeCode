package Java8;

import java.util.List;

public class UseStreame {
    public static void main(String[] args) {
        List<Integer>list = List.of(1,2,8,0,1,2);
        System.out.println("Orignal : "+list);
        List<Integer>newList = list.stream()
                .map(x->x*10)
                .distinct()
                .toList();
        System.out.println("New List : "+newList);
        System.out.println("Orignal : "+list);
    }
}
