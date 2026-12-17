package src.LeetCode.Array;

import java.util.Arrays;

// 3447. Assign Elements to Groups with Constraints
// https://leetcode.com/problems/assign-elements-to-groups-with-constraints/
public class AssignElementstoGroupswithConstraints {
    // 소수 체
    // 소수 찾기 알고리즘 : 배수 다 지워버리기 ㅇㅂㅇ
    public int[] assignElements(int[] groups, int[] elements) {
        int[] result = new int[groups.length];

        // 10^5
        int MAX = 100000;
        int[] ans = new int[MAX + 1];
        Arrays.fill(ans, -1);
        boolean[] seen = new boolean[MAX + 1];

        for(int i = 0; i < elements.length; i++) {
            int value = elements[i];
            if (seen[value]) {
                continue; // 건너뜀
            }

            seen[value] = true;
            for(int j = value; j <= MAX; j += value) {
                if (ans[j] == -1) {
                    ans[j] = i; // i 인덱스 추가
                }
            }
        }

        for (int i = 0; i < groups.length; i++) {
            result[i] = ans[groups[i]];
        }

        return result;
    }
}
