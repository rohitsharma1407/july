import java.util.ArrayList;
public class swaparrlist {
    public static void swapElement(ArrayList<Integer> list, int idx, int idx2){
        for(int i = 0; i < list.size(); i++) {
            if(i == idx) {
                int temp = list.get(i);
                list.set(i, list.get(idx2));
                list.set(idx2, temp);
            }
        }
    }
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println("Original List: " + list);
        swapElement(list, 1, 3); // Swapping elements at index 1 and 3
        System.out.println("List after swapping: " + list);
    }
}
