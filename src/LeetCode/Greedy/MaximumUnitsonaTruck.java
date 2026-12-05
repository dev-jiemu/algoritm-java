package src.LeetCode.Greedy;

import java.util.Arrays;

// 1710. Maximum Units on a Truck
// https://leetcode.com/problems/maximum-units-on-a-truck/
public class MaximumUnitsonaTruck {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        int result = 0;

        // 박스 용량대로 내림차순 정렬하면 될듯
        Arrays.sort(boxTypes, (a, b) -> b[1] - a[1]);

        for(int[] box : boxTypes) {
            if (truckSize == 0) {
                break;
            }

            int take = Math.min(truckSize, box[0]); // 몇개 실을건지 정함
            result += take * box[1];
            truckSize -= take;
        }

        return result;
    }
}
