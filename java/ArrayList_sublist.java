//ArrayList_sublist

import java.util.*;

class Main {
    public static void main(String[] args) {
        ArrayList<Integer> arNum = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4, 5));
        arNum.remove(2); // 먼저 삭제 -> arNum은 [1, 2, 4, 5] (크기 4)
        List<Integer> sub = arNum.subList(1, 4); // 인덱스 1~3 추출

        for (Integer i : sub) {
            System.out.print(i + " "); // 출력: 2 4 5
        }
    }
}
