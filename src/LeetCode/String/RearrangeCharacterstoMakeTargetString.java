package src.LeetCode.String;

// 2287. Rearrange Characters to Make Target String
// https://leetcode.com/problems/rearrange-characters-to-make-target-string/description/
public class RearrangeCharacterstoMakeTargetString {
    public int rearrangeCharacters(String s, String target) {
        int result = Integer.MAX_VALUE;

        int[] tCount = new int[26];
        int[] sCount = new int[26];

        for(char c : s.toCharArray()) {
            sCount[c - 'a']++;
        }

        for(char c : target.toCharArray()) {
            tCount[c - 'a']++;
        }

        for(int i = 0; i < 26; i++) {
            if(tCount[i] > 0) {
                result = Math.min(result, sCount[i] / tCount[i]);
            }
        }

        return result;
    }
}
