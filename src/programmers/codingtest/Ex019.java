package programmers.codingtest;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

// https://school.programmers.co.kr/learn/courses/30/lessons/42576
public class Ex019 {

    public static void main(String[] args) {
        System.out.println(solution(new String[]{"leo", "kiki", "eden"}, new String[]{"eden", "kiki"}));
        System.out.println(solution(new String[]{"marina", "josipa", "nikola", "vinko", "filipa"}, new String[]{"josipa", "filipa", "marina", "nikola"}));
        System.out.println(solution(new String[]{"mislav", "stanko", "mislav", "ana"}, new String[]{"stanko", "ana", "mislav"}));
    }

    public static String solution(String[] participant, String[] completion) {
        Map<String, Integer> map = new HashMap<>();

        for (String person : participant) {
            map.put(person, map.getOrDefault(person, 0) + 1);
        }

        for (String person : completion) {
            map.put(person, map.get(person) - 1);
        }

        Iterator<String> iter = map.keySet().iterator();
        while (iter.hasNext()) {
            String key = iter.next();
            Integer value = map.get(key);

            if (value == 1) {
                return key;
            }
        }

        return null;
    }

}