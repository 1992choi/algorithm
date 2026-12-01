
package programmers.codingtest;

import java.util.*;

// 저자 출제 - 제출할 수 없는 문제라서 클로드로 판단했을 때는 올바르게 구현된 것 확인.
public class Ex018 {

    public static void main(String[] args) {
        System.out.println(solution(new int[]{1, 2, 3, 4, 8}, 6));
        System.out.println(solution(new int[]{2, 3, 5, 9}, 10));
    }

    public static boolean solution(int[] arr, int target) {
        Set<Integer> set = new HashSet<>();

        for (int num : arr) {
            if (set.contains(target - num)) {
                return true;
            }

            set.add(num);
        }

        return false;
    }

}