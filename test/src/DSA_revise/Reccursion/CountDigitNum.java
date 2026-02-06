package DSA_revise.Reccursion;

public class CountDigitNum {
    public static void main(String[] args) {
        int num = -1;
//        System.out.println(countDigit(num));
//        printDigitInOrder(-12345);
        System.out.println(revNum(123));
    }


    private static int countDigit(int num) {
        if(num==0)
            return 0;
        return 1+ countDigit(num/10);
    }
    static void printDigitInOrder(int n){
        if(n==0)
            return;
        printDigitInOrder(n/10);
        System.out.println(n%10);
    }
    static int revNum(int n){
        if(n==0)
            return n;
        return n % 10 + revNum(n/10)*10;
    }
}
