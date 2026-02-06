package DSA_revise.clg_dsa;

public class CharCount {
    public static void main(String[] args) {
        int[]fre = new int[128];
        String s = "Hello My name Java, A programming language";
        for(int i =0;i<s.length();i++){
            fre[s.charAt(i)]++;
        }
        for(int i =0;i<fre.length;i++){
            if(fre[i]!=0)
                System.out.println(((char)(i))+" : "+fre[i]);
        }
    }
}
