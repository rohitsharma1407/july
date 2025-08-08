import java.util.ArrayList;
public class arraylist {
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList <>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        // list.add(2 ,50);
        // list.set(2, 60);
        // System.out.println("ArrayList: " + list);
        // System.out.println(list.get(3));
        // list.remove(3);
        // System.out.println("ArrayList: " + list);
        // System.out.println(list);
        // System.out.println(list.contains(20));
        // System.out.println(list.contains(12));
        // System.out.println(list.size());

        // print array list
        for(int i = 0 ; i < list.size() ; i ++){
            System.out.println(list.get(i));
        }

        for(int i = list.size()-1 ; i >= 0 ; i --){
            System.out.println(list.get(i));
        }
    }
}
