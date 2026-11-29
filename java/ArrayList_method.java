import java.util.*;

class Main {
  public static void main(String[] args) {
    ArrayList<String> groomiFriends = new ArrayList<String>();
    groomiFriends.add("김구름");
    groomiFriends.add("김두부");
    groomiFriends.add("김콩");
    groomiFriends.add("김굴흠");
    for (String s : groomiFriends) {
      System.out.println(s);
    }
    System.out.println("새로운 친구 추가");
    groomiFriends.remove(2);
    groomiFriends.set(2, "김구름구름");
    for (String s : groomiFriends) {
      System.out.println(s);
    }
    if (groomiFriends.indexOf("김구름") == 0) {
      System.out.println("xx");
    } else {
      System.out.println("oo");
    }
  }
}
/*
김구름
김두부
김콩
김굴흠
새로운 친구 추가
김구름
김두부
김구름구름
xx
*/
