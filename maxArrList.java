import java.util.ArrayList;
public class maxArrList {

    public static int maxElement(ArrayList<Integer> list) {
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < list.size(); i++) {
            if(list.get(i) > max){
                max = list.get(i);
            }
        }
        return max;
        }

    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 1 ; i <= 5 ; i ++){
            list.add(i * 2);
        }

        System.out.println("ArrayList: " + list);
        System.out.println(maxElement(list));
    }
}