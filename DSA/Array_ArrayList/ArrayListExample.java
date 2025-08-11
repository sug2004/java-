    package DSA.Array_ArrayList;

    import java.util.ArrayList;
    import java.util.Scanner;

    public class ArrayListExample {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            ArrayList<Integer> list = new ArrayList<>();
    //        list.add(66);
    //        list.add(56);
    //        list.add(332);
    //        list.add(34);
    //        list.add(965);
    //        list.add(89);

    // .contains to return a boolean if the value is avail in the list
    //        System.out.println(list.contains(66)); in true/false

    // .set just replace the index with new value
    //        list.set(0,99);

    // .remove aids to remove a index from a list
    //        list.remove(2);

            // input in Loop
            for (int i=0;i<5;i++){
                list.add(sc.nextInt());
            }

            //output in index wise
            for (int i=0;i<5;i++){
                System.out.println(list.get(i)); // pass index here using .get(index)
            }

            //System.out.println(list);
        }
    }
