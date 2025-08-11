import java.util.*;
public class c {

    public static int summation(int n) {
        int sum = 0;
        for (int i = 0; i <= n; i++) {
            sum+=i;
        }
        return sum;
    }
    public static int sum(int[] arr){
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum += arr[i];
        }
        if(sum>0) return sum;
        return 0;
    }

    public static String CalendarMon(String date){
        StringBuilder d = new StringBuilder(date);
        String month = d.substring(3,5);
        return getString(month);
    }

    private static String getString(String month) {
        if (month.equals("01")) return "January";
        else if (month.equals("02")) return "February";
        else if (month.equals("03")) return "March";
        else if (month.equals("04")) return "April";
        else if (month.equals("05")) return "May";
        else if (month.equals("06")) return "June";
        else if (month.equals("07")) return "July";
        else if (month.equals("08")) return "August";
        else if (month.equals("09")) return "September";
        else if (month.equals("10")) return "October";
        else if (month.equals("11")) return "November";
        else if (month.equals("12")) return "December";
        else return "Invalid month";
    }

    public static String midEle(String input){
//        int n = 0;
//        if(input.length()%2 == 0 ) n = input.length()/2;
//        else n = (input.length()+1)/2;
        int n = n = input.length()/2;
        String result = Character.toString(input.charAt(n - 1)) + input.charAt(n) + input.charAt(n + 1);
        return result;
    }

    public static String UpperCase(String input){
        StringBuilder newStr = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            if( i==0  ) newStr.append(Character.toUpperCase(input.charAt(i)));
            else if (input.charAt(i-1) == ' ') newStr.append(Character.toUpperCase(input.charAt(i)));
            else newStr.append(input.charAt(i));
        }
        return newStr.toString();
    }

    public static String CommonPart(String s1,String s2){
        String result = "";
        if(s1.length()<s2.length()){
            
        }

        return "";
    }

    public static void main(String[] args) {
//        System.out.println(CalendarMon("21-12-1112"));
        System.out.println(UpperCase("She is        happy."));
    }
}
