//Iterator_역순
//반복자인데, 마지막 읽은 위치를 저장해 두는거가 Iterator

import java.util.*;

class Main {
    public static void main(String[] args) {
        ArrayList<String> arName = new ArrayList<String>(Arrays.asList("kim", "goo", "rem", "mung", "mung2"));
        arName.remove(2);

        ListIterator<String> it = arName.listIterator(arName.size());
        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
        /*
        mung2
        mung
        goo
        kim
         */
    }
}
