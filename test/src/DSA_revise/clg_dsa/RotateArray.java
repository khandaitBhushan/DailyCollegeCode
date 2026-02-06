package DSA_revise.clg_dsa;

import java.util.Arrays;

public class RotateArray {
    public static void main(String[] args) {
        int[]arr = new int[]{1,2,3,4,5,6,7,8,9,10};
        int k = 4;
        k = k%arr.length;
        rev(arr,arr.length-k, arr.length-1);
        rev(arr,0, arr.length-k-1);
        rev(arr,0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    private static void rev(int[]arr,int s,int e){
        while (s<e){
            allBasicSorts.swap(arr,s,e);
            s++;
            e--;
        }
    }
}
