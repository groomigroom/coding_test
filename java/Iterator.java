//Iterator
//반복자인데, 마지막 읽은 위치를 저장해 두는거가 Iterator

import java.util.*;

class Main {
    public static void main(String[] args) {
        ArrayList<String> arName = new ArrayList<String>(Arrays.asList("kim", "goo", "rem", "mung", "mung2"));
        arName.remove(2);

        Iterator<String> it = arName.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        /*
        kim
        goo
        mung
        mung2
         */
    }
}
