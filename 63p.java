import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[] arr = new int[N];
        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int[] arrHap = new int[N];
        for(int k = 0; k < arr.length; k++) {
            if (k == 0) {
                arrHap[k] = arr[k];
            } else {
                arrHap[k] = arrHap[k-1] + arr[k];
                System.out.println(arrHap[k]);
            }
        }
        for(int l = 0; l < M; l++) {
            int i = sc.nextInt();
            int j = sc.nextInt();
            System.out.println(i + "부터 " + j + "번까지의 구간합은 " + (arrHap[j]-arrHap[i-1]) + "입니다.");
        }
    }
}
