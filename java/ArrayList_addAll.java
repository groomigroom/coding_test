import java.util.*;

class Main {
  public static void main(String[] args) {
    ArrayList<Integer> arNum = new ArrayList<Integer>(Arrays.asList(1, 2, 3));
    ArrayList<Integer> arNum2 = new ArrayList<Integer>(Arrays.asList(4, 5, 2));

    arNum.addAll(arNum2);
    for (Integer i : arNum) {
      System.out.println(i);
    }
  }
}
/*
11
22
33
44
55
*/
