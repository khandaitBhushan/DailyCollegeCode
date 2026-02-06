package ClassAssignments.Assignments_18.Custom_Sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionMethods {
    public static void main(String[] args) throws InstantiationException, IllegalAccessException {
        ArrayList<Integer> arr = new ArrayList<>(List.of(55,99,41,28,65,42,69));
        System.out.println(arr);
        // sort an array
        Collections.sort(arr);
        System.out.println(arr);

        // binary search on sorted array
        System.out.println(Collections.binarySearch(arr,42));

        // rotate array by k terms
        Collections.rotate(arr,3);
        System.out.println(arr);

        // find min or max with collections
        System.out.println(Collections.min(arr));

        // find frequency
        System.out.println(Collections.frequency(arr,69));

        // collectons.replace(_, _, _)
        System.out.println(Collections.replaceAll(arr,41,0));
        System.out.println(arr);

        // collections.shuffle
        Collections.shuffle(arr);
        System.out.println(arr);

        System.out.println("_______________________");
        Student s = Student.class.newInstance();
        System.out.println(s);

    }
}
