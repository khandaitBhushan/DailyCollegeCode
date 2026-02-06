package DSA_revise.clg_dsa;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class DistinctArrayElement {
    public static void main(String[] args) {
        int[]arr = new int[]{9,8,3,6,7,4,3,5,8,4,2,3,9,1,5,1,2,3,9,4};
        approch_1(arr);
        // approch 2 sort then use == to see is there maching number has tc O(nlogn)

    }
    private static void approch_1(int[]arr){
        Set<Integer> set = new HashSet<>();
//        ArrayList<Integer>ans = new ArrayList<>();
        for(int i : arr){
            if(!set.contains(i)){
                set.add(i);
//                ans.add(i);
            }
        }
        System.out.println(set);
    }
}
