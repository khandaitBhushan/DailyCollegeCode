package DSA_revise.clg_dsa;

public class ReverseInt {
    public static void main(String[] args) {
        int n = 321;
        int ans = 0;

        while(n>0){
            ans =(ans*10)+ n%10;
            n/=10;
        }
        System.out.println(ans); // tc O(log to base 10)~~ log(n) where n = num of digit
    }
}