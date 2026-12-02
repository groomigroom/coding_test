 //ArrayList_sublist

import java.util.*;

class Main {
   public static void main(String[] args) {
       ArrayList<Integer> arNum = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5));
        List<Integer> sub = arNum.subList(1,4);
        arNum.remove(2);
       for(Integer i : sub) {
            System.out.print(i + " ");
       }
    }
}
