import java.util.*;

class Main {
  public static void main(String[] args) {
    ArrayList<Integer> arNum = new ArrayList<Integer>();
    arNum.add(1);
    arNum.add(2);
    arNum.add(3);
    arNum.add(4);
    arNum.add(5);
    arNum.add(2, 100);
    for (Integer i : arNum) {
      System.out.print(i + " ");
    }
  }
}
//1 2 100 3 4 5 
