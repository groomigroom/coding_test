import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    String numberStr = "12345";
    int sum = 0;
    for (int i = 0; i < numberStr.length(); i++) {
      sum += Integer.parseInt(numberStr.charAt(i));
    }
    System.out.println(sum);
  }
}
