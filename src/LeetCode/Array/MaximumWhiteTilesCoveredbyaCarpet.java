package src.LeetCode.Array;

import java.util.Arrays;

// 2271. Maximum White Tiles Covered by a Carpet
// https://leetcode.com/problems/maximum-white-tiles-covered-by-a-carpet/description/
public class MaximumWhiteTilesCoveredbyaCarpet {
    public int maximumWhiteTiles(int[][] tiles, int carpetLen) {
        // 정렬하고 시작
        Arrays.sort(tiles, (a, b) -> Integer.compare(a[0], b[0]));

        int best = 0;
        int full = 0; // 완전 다 덮인거
        int r = 0; // 아직 완전히 못 덮은 첫덩어리

        for(int i = 0; i < tiles.length; i++) {
            // 카펫 사이즈보다 타일이 크면 그냥 종료 (더 볼필요가 없음)
            if (tiles[i][1] - tiles[i][0] + 1 >= carpetLen) {
                return carpetLen;
            }

            int end = tiles[i][0] + carpetLen - 1;

            while(r < tiles.length && tiles[r][1] <= end) {
                full += tiles[r][1] - tiles[r][0] + 1;
                r++;
            }

            // 일부만 겹치는 경우
            int partial = 0;
            if (r < tiles.length && tiles[r][0] <= end) {
                partial = end - tiles[r][0] + 1;
            }

            best = Math.max(best, full + partial);

            // 다음 시작점 보기 전에 현재 덩어리 제거
            full -= tiles[i][1] - tiles[i][0] + 1;
        }

        return best;
    }
}
