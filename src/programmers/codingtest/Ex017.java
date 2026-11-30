
package programmers.codingtest;

import java.util.ArrayDeque;
import java.util.Queue;

// https://school.programmers.co.kr/learn/courses/30/lessons/159994
public class Ex017 {

    public static void main(String[] args) {
        System.out.println(solution(new String[]{"i", "drink", "water"}, new String[]{"want", "to"}, new String[]{"i", "want", "to", "drink", "water"}));
        System.out.println(solution(new String[]{"i", "water", "drink"}, new String[]{"want", "to"}, new String[]{"i", "want", "to", "drink", "water"}));
    }

    public static String solution(String[] cards1, String[] cards2, String[] goal) {
        Queue<String> queueCards1 = new ArrayDeque<>();
        Queue<String> queueCards2 = new ArrayDeque<>();

        for (String card : cards1) {
            queueCards1.add(card);
        }

        for (String card : cards2) {
            queueCards2.add(card);
        }

        for (String goalStr : goal) {
            if (goalStr.equals(queueCards1.peek())) {
                queueCards1.poll();
            } else if (goalStr.equals(queueCards2.peek())) {
                queueCards2.poll();
            } else {
                return "No";
            }
        }

        return "Yes";
    }

}