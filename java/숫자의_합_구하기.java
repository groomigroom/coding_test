import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    String numberStr = "123451";
    int sum = 0;
    for (int i = 0; i < numberStr.length(); i++) {
      sum += numberStr.charAt(i) - '0';
    }
    System.out.println(sum);
  }
}

-----------------------------------------------
//답지 코드
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner sce = new Scanner(System.in);
    int N = sc.nextInt();

    String sNum = sc.next();
    char[] cNum = sNum.toCharArray();
    int sum = 0;
    for (int i = 0; i < cNum.length; i++) {
      sum += cNum[i] - '0';
    }
    System.out.print(sum);
  }
}
