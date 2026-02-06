package DSA_revise;

public class FrequencyInString {
    public static void main(String[] args) {
        String s = "Bhushan";
        int[] fre = new int[256];
        char first = (char)0;
        for(char ch : s.toCharArray()){
            fre[ch-first]++;
        }

        System.out.println("Frequency of each char : ");
        for(int i =0;i<fre.length;i++){
            if(fre[i]!=0){
                System.out.println((char)(i) +" : "+fre[i]);
            }
        }

    }
}
