import java.util.*;

class Main {
  public static void main(String[] args) {
    ArrayList<Integer> arNum = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4, 5));

    List<Integer> sub = arNum.subList(1, 4); //범위로 잘라주는거
    System.out.println("subList");
    for (Integer i : sub) {
      System.out.println(i);
    }

    arNum.set(2, 100);
    System.out.println("subList");
    for (Integer i : sub) {
      System.out.println(i);
    }
    
    sub.set(1, 200);
    System.out.println("arNum");
    for (Integer i : arNum) {
      System.out.println(i);
    }

    sub.clear();
    System.out.println("arNum");
    for (Integer i : arNum) {
      System.out.println(i);
    }
  }
}
/*
subList
2
3
4
subList
2
100
4
arNum
1
2
200
4
5
arNum
1
5
*/
