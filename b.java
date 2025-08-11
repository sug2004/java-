import java.util.*;

public class b {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s1 = scanner.nextLine();
        String s2 = scanner.nextLine();
        scanner.close();

        String commonPart = findMatchingPart(s1, s2);
        System.out.println(commonPart);
    }

//    private static String findCommonPart(String s1, String s2) {
//        int minLength = Math.min(s1.length(), s2.length());
//        for (int i = 0; i < minLength; i++) {
//            if (s1.regionMatches(s1.length() - minLength + i, s2, 0, minLength - i)) {
//                return s1.substring(s1.length() - minLength + i);
//            }
//        }
//        return "";
//    }

    private static String findMatchingPart(String s1,String s2){
        Set<Character> set1 = new HashSet<>();
        Set<Character> set2 = new HashSet<>();
        Set<Character> result = new HashSet<>();
        for(char c: s1.toCharArray()){
            set1.add(c);
        }
        for(char c: s2.toCharArray()){
            set2.add(c);
        }
        for (char c : set1){
            if (set2.contains(c)){
                result.add(c);
            }
        }
        List<Character> resultList = new ArrayList<>(result);
        Collections.reverse(resultList);

        StringBuilder resultStr = new StringBuilder();
        for (char c : resultList){
            resultStr.append(c);
        }

        return resultStr.toString();
    }
}
