# coding_test

* https://school.programmers.co.kr/learn/courses/30/lessons/340204?language=java
* https://school.programmers.co.kr/learn/courses/30/lessons/340201?language=python3 이건 자바도

# 요즘 추세
* IDE에서 작성 후 복붙이 불가
* Debugger 사용 불가 하므로
* Console 출력으로 연습

이거부터 보기 9분 28초 BFS 문제
https://www.youtube.com/watch?v=ansd5B27uJM&list=PLi-xJrVzQaxXC2Aausv_6mlOZZ2g2J6YB&index=3


https://github.com/groomigroom/coding_test/blob/main/java/%EA%B3%84%EC%88%98%EC%A0%95%EB%A0%AC.java 이게 36쪽꺼인데 분석하기

*  https://github.com/groomigroom/coding_test/blob/main/java/%EA%B2%B0%ED%95%A8_%EC%9E%88%EB%8A%94_%EC%BD%94%EB%93%9C_%EC%98%88%EC%A0%9C.java
위에꺼가 26-29쪽인데, 맥북으로 확인


* https://github.com/groomigroom/coding_test/blob/main/java/BufferedReader%EC%99%80_BufferedWriter.java
* 35쪽꺼 위에꺼 맥북으로 확인

* https://github.com/groomigroom/coding_test/blob/main/java/Comparable%EC%9D%84_%EC%9D%B4%EC%9A%A9%ED%95%9C_%EB%8B%A4%EC%A4%91_%EC%A1%B0%EA%B1%B4_%EC%A0%95%EB%A0%AC.java
* 44쪽꺼 분석하기

* https://github.com/groomigroom/coding_test/blob/main/java/Comparator%EB%A5%BC_%EC%9D%B4%EC%9A%A9%ED%95%9C_%EB%8B%A4%EC%A4%91_%EC%A1%B0%EA%B1%B4_%EC%A0%95%EB%A0%AC.java
* 46쪽꺼 분석하기

* https://github.com/groomigroom/coding_test/blob/main/java/%EC%9D%B4%EC%B0%A8%EC%9B%90_ArrayList.md
* 책47쪽꺼 분석해서 만들기

* 52쪽부터 일단 읽고 나서.

```
 //ArrayList_sublist

import java.util.*;

class Main {
   public static void main(String[] args) {
       ArrayList<Integer> arNum = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5));
        List<Integer> sub = arNum.subList(1,4);
        arNum.remove(2);
       for(Integer i : sub) {
            System.out.print(i + " ");
       }
    }
}

//------------------------

//LinkedList.java
import java.util.*;

class Main {
   public static void main(String[] args) {
        LinkedList<String> arName = new LinkedList<String>();
       arName.add("김구름");
       //2개더 추가하기 그리고 (1, "김구름이")이런식으로도 추가하기

    //위에꺼 for 방식으로 print 하기
   }
}

//---‐---:-:-;-;-;-;-;-;-;-,-;-;-;

//위에꺼 파일에다가 iterator 추가하기
반복자인데, 마지막 읽은 위치를 저장해 두는거가 iterator
임포트 자바 유틸 별은 그대로
Iterator<String> it = arName.iterator();
while(it.hasNext()) {
    System.out.println(it.next());
}

//---;-;'xbxbxnxnxnxnxnxnxn

//이번에는 Iterator 역순으로 뽑는거
이런거는 ListIterator가 가능
ListIterator<String> it = arName.listIterator(arName.size());
while(it.hasPrevious()) {
    System.out.println(it.previous());
}

```
