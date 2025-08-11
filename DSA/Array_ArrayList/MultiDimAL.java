package DSA.Array_ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class MultiDimAL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        //Initialisation of (array of array)
        for (int i = 0;i<3;i++){
            list.add(new ArrayList<>());
        }

        //add elements
        for (int i = 0;i<3;i++){
            for (int j = 0;j<3;j++){
                list.get(i).add(sc.nextInt());
            }
        }

        //output of list
        System.out.println(list);
    }
}
