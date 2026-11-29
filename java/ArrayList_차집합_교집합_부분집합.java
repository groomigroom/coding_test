import java.util.*;

class Main {
  public static void main(String[] args) {
    ArrayList<Integer> arNum = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4));
    ArrayList<Integer> arNum2 = new ArrayList<Integer>(Arrays.asList(2, 3));

    System.out.println("차집합 =====");
    ArrayList<Integer> arNumRemove = new ArrayList<Integer>(arNum);
    arNumRemove.removeAll(arNum2);
    for (Integer i : arNumRemove) {
      System.out.println(i);
    }

    System.out.println("교집합 =====");
    ArrayList<Integer> arNumRetain = new ArrayList<Integer>(arNum);
    arNumRetain.retainAll(arNum2);
    for (Integer i : arNumRetain) {
      System.out.println(i);
    }

    System.out.println("부분집합 =====");
    if (arNum.containsAll(arNum2)) {
      System.out.println("부분집합");
    } else {
      System.out.println("부분집합 아님!!!!!!!!!!!!!!!!!!!!!!!!!");
    }
  }
}
/*
차집합 =====
1
4
교집합 =====
2
3
부분집합 =====
부분집합
*/
