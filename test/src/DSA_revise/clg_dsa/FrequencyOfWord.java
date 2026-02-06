package DSA_revise.clg_dsa;

import java.util.HashMap;
import java.util.Map;

public class FrequencyOfWord {
    public static void main(String[] args) {
        String s = "java is good java is easy";
        String[] arr = s.split(" ");
        HashMap<String,Integer> map = new HashMap<>();
        for(String str: arr){
            map.put(str,map.getOrDefault(str,0)+1);
        }
        for(Map.Entry<String,Integer> i: map.entrySet()){
            System.out.println(i.getKey()+" : "+i.getValue() );
        }
        // over all tc : o(n)
        // tc for split = O(n)    same string will come and counted
        // tc to traverse string O(n)
        // sc = 2*O(n)~~ O(n)
    }
}
