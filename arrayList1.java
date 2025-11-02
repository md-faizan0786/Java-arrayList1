import java.util.ArrayList;
public class arrayList1 {
    public static void main(String args[]) {
        // className objectName = new classname();
        ArrayList<Integer> list = new ArrayList<>();

        //Add operation
        list.add(1);     //O(1)
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.add(1, 9);   //O(n)

        System.out.println(list);


        // // Get operation   
        // int element = list.get(2);   //O(1)
        // System.out.println(element);

        // //Delete
        // list.remove(3);
        // System.out.println(list);

        //Set
        list.set(2, 10);
        System.out.println(list);


        //contains
        System.out.println(list.contains(1));
        System.out.println(list.contains(11));
    }
}