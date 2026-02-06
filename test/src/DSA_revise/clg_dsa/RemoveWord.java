package DSA_revise.clg_dsa;

public class RemoveWord {
    public static void main(String[] args) {
        String str = "Java is very powerful language";
        String rm = "very";

        String[]arr = str.split(" ");
        StringBuilder b = new StringBuilder();
        for(int i =0;i<arr.length;i++) {
            if (!arr[i].equals(rm)) {
                b.append(arr[i]);
                if(arr.length-1 !=i)
                    b.append(' ');
            }
        }
        System.out.println(b);
    }
}
