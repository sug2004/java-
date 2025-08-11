package Common10;

import java.util.HashMap;

public class ValidAnagram {
    public static boolean isAnagram(String a, String b){
        if(a.length() != b.length()){
            return false;
        }
        HashMap<Character,Integer> map = new HashMap<>();
        for(char c : a.toCharArray()){
            map.put(c, map.get(c));
        }
        for (char c : b.toCharArray()) {
            if (!map.containsKey(c)) return false;
            map.put(c, map.get(c) - 1);
            if (map.get(c) == 0) map.remove(c);
        }
        return map.isEmpty();
    }
}
