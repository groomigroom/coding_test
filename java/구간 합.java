import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        //합 배열
        int[] arrHap = new int[8];
        for(int j = 0; j < arrHap.length; j++) {
            if (j == 0) {
                arrHap[j] = arr[j];
            } else {
                arrHap[j] = arrHap[j-1] + arr[j];
            }
        }
        for(int i = 0; i < arrHap.length; i++) {
            System.out.println(arrHap[i]);
        }
        //인덱스 1에서 3까지 구간합
        System.out.println(arrHap[3]-arrHap[1-1]);
    }
}
