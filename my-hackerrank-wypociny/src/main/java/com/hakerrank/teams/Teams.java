package com.hakerrank.teams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Teams {
    public static List<Integer> acmTeam(List<String> topic) {
        int subjects = 0;
        int teams = 0;

        if (topic.isEmpty()) {
            return Arrays.asList(subjects, teams);
        }
        List<List<String>> teamsList = new ArrayList<>();
        int topics = topic.size();
        for (int i = 1; i < (topics/2)+1; i++) {
            teamsList.add(Arrays.asList(topic.get(i-1), topic.get(i)));
        }
        for (int i = 1; i < topics; i++) {
            int other = topics - i;
            if (other != i) {
                teamsList.add(Arrays.asList(topic.get(i), topic.get(other)));
            } else {
                teamsList.add(Arrays.asList(topic.get(i), topic.get(0)));
            }
        }

        for (int i = 0; i < teamsList.size(); i++) {
            String c1 = teamsList.get(i).get(0);
            String c2 = teamsList.get(i).get(1);
            int canManage = 0;
            for (int j = 0; j < c1.length(); j++) {
                if (c1.charAt(j) == '1' || c2.charAt(j) == '1') {
                    canManage++;
                }
            }
            subjects = Math.max(subjects, canManage);
            if (canManage == subjects) {
                teams++;
            }
        }
        return Arrays.asList(teamsList.size(), teams);
    }

    public static void main(String[] args) {
        System.out.println(acmTeam(Arrays.asList("10101", "11100", "11010", "00101")));
    }
}
