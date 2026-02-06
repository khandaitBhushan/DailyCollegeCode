package DSA_revise;

public class RemoveWord {
    public static void main(String[] args) {
        String s = "This is java program";
        System.out.println(s);
        s = removeWord(s,"java");
        System.out.println(s);

    }

    // buggy
    private static String removeWord(String a,String b){
        StringBuilder str = new StringBuilder();
        for(int i =0;i<a.length();i++){
            boolean flag = false;
            for (int j = i; j < a.length(); j++) {
                if(a.charAt(j)!= b.charAt(j)){
                    flag = true;
                    break;
                }
            }
            if(flag) {
                str.append(a.charAt(i));
                i += b.length();
            }
        }
        return str.toString();
    }


}
