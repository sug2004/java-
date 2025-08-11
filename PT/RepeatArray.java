package PT;//
//import java.util.HashMap;
//
//public class PT.RepeatArray {
//    public static void main(String[] args) {
//        int[] arr = {1, 2, 4, 1, 4, 3};
//
//        HashMap<Integer, Integer> freqMap = new HashMap<>();
//        int maxFreq = 0;
//        int mostFrequentElement = arr[0];
//
//        for (int num : arr) {
//            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
//            if (freqMap.get(num) > maxFreq) {
//                maxFreq = freqMap.get(num);
//                mostFrequentElement = num;
//            }
//        }
//
//        System.out.println("Most Frequent Element: " + mostFrequentElement);
//    }
//}

public class RepeatArray {
    public static void main(String[] args) {
        int[] arr = {1,2,4,1,4,3};

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i] == arr[j]) {
                    if(found) break;
                    System.out.println(arr[i]);
                    found = true;
                    break;
                }
            }
        }
    }
}