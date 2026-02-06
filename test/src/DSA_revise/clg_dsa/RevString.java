package DSA_revise.clg_dsa;

public class RevString {
    public static void main(String[] args) {
        String str = "Helloworld";
        StringBuilder b = new StringBuilder(str);
        int i =0,e = str.length()-1;
        while (i<e){
            char ch = b.charAt(i);
            b.setCharAt(i,b.charAt(e));
            b.setCharAt(e,ch);
            e--;
            i++;
        }
        System.out.println(b);
    }
}
