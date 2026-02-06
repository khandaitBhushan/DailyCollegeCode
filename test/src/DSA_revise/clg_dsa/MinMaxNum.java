package DSA_revise.clg_dsa;

public class MinMaxNum {
    public static void main(String[] args) {
        int[]arr = new int[]{8,9,7,3,4,6,5,2,1,4,6,1};
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int i : arr){
            if(max<i)
                max = i;
            if(min>i)
                min = i;
        }
        System.out.println("Min : "+min);
        System.out.println("Max : "+max);
    }
}
