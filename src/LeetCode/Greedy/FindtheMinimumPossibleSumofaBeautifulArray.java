package src.LeetCode.Greedy;

// 2834. Find the Minimum Possible Sum of a Beautiful Array
// https://leetcode.com/problems/find-the-minimum-possible-sum-of-a-beautiful-array/
public class FindtheMinimumPossibleSumofaBeautifulArray {
    // 반절에 포함된 큰 숫자는 안담는 방법
//    public int minimumPossibleSum(int n, int target) {
//        long sum = 0;
//        int half = target / 2;
//        int num = 1;
//        int count = 0;
//
//        while (count < n) {
//            sum += num;
//            count++;
//
//            if (num == half) {
//                num = target;
//            } else {
//                num++;
//            }
//        }
//
//        return (int) (sum % 1_000_000_007);
//    }

    // 근데 이걸 공식으로 풀면 더 빠르다네? feat. claude
    // (첫 수 + 끝 수) × 개수 ÷ 2
    public int minimumPossibleSum(int n, int target) {
        long half = target / 2;

        long first = Math.min(n, half);
        long sum = (1 + first) * first / 2;

        // 뒤 덩어리 - 남은 개수만큼
        long rest = n - first;
        if (rest > 0) {
            long last = target + rest - 1;
            sum += (target + last) * rest / 2;
        }

        return (int) (sum % 1_000_000_007);
    }
}
