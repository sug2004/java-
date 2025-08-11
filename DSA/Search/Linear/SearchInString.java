package DSA.Search.Linear;

public class SearchInString {
    public static void main(String[] args) {
        String word = "Character";
        char target = 'z';

        System.out.println(search2(word,target));

    }

    static boolean search(String str,char target){
        if(str.length() == 0) {
            return false;
        }
        for (int i = 0;i<str.length();i++){
            if(target == str.charAt(i)){
                return true;
            }
        }
        return false;
    }

    static boolean search2(String str, char target){
        if(str.length() == 0){
            return false;
        }
        for(char ch : str.toCharArray()){
            if(target == ch){
                return true;
            }
        }
        return false;
    }

}
