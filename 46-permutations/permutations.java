
import java.util.*;

class Solution {

    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        List<Integer> temp = new ArrayList<>();

        boolean[] used = new boolean[nums.length];

        solve(nums, temp, result, used);

        return result;
    }

    public void solve(int[] nums, List<Integer> temp,
                      List<List<Integer>> result, boolean[] used) {

        if (temp.size() == nums.length) {
            result.add(new ArrayList<>(temp));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (used[i] == false) {

                temp.add(nums[i]);

                used[i] = true;

                solve(nums, temp, result, used);

                temp.remove(temp.size() - 1);

                used[i] = false;
            }
        }
    }
}
