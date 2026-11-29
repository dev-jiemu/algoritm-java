package src.LeetCode.Math;

// 1041. Robot Bounded In Circle
// https://leetcode.com/problems/robot-bounded-in-circle/description/
public class RobotBoundedInCircle {
    public boolean isRobotBounded(String instructions) {
        // 0=북, 1=동, 2=남, 3=서
        int[] dx = {0, 1, 0, -1};
        int[] dy = {1, 0, -1, 0};

        int x = 0;
        int y = 0;
        int dir = 0;

        for(char c : instructions.toCharArray()) {
            if (c == 'G') {
                x += dx[dir];
                y += dy[dir];
            } else if (c == 'R') {
                dir = (dir + 1) % 4;
            } else { // L
                dir = (dir + 3) % 4;
            }
        }

        // 원점으로 돌아왔거나, 북쪽이 아닌 방향을 보고 있으면 반복 시 갇힘
        return (x == 0 && y == 0) || dir != 0;
    }
}
