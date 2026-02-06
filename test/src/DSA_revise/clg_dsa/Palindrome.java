package DSA_revise.clg_dsa;

public class Palindrome {
    public static void main(String[] args) {
        String str = "madam";
        boolean isPan = true;
        int i =0,e = str.length()-1;
        while (i<e){
            if(str.charAt(i)!=str.charAt(e)){
                isPan = false;
                break;
            }
            i++;e--;
        }
        if(isPan)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}
