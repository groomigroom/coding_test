import java.util.*;

public class Main {
    public static void main(String[] args) {
      //N = 과목의 개수
      int N = 3;
      //subjectScores = 각 과목별 점수들 배열
      int[] subjectScores = {40, 80, 60};

      int maxScore = 0;
      for (int i = 0; i < subjectScores.length; i++) {
        if (subjectScores[i] > maxScore) {
          maxScore = subjectScores[i];
        }
      }

      /*
      for로 각 과목별 점수들 배열 돌려서

      ===>
      */

      double[] lastScores = new double[subjectScores.length];
      
      for (int i = 0; i < subjectScores.length; i++) {
        lastScores[i] = (double)subjectScores[i]/maxScore*100;
      }

      double lastSum = 0;

      for (int i = 0; i < subjectScores.length; i++) {
        lastSum += lastScores[i];
      }

      System.out.println((double)lastSum/N);
    }
}
