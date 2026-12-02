
public class Solution {
    private List<List<Integer>> res = new ArrayList<>();
    private Map<Integer, Integer> count = new HashMap<>();

    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        List<Integer> A = new ArrayList<>();
        for (int num : nums) {
            if (!count.containsKey(num)) A.add(num);
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        backtrack(A, target, new ArrayList<>(), 0);
        return res;
    }

    private void backtrack(List<Integer> nums, int target, List<Integer> cur, int i) {
        if (target == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        if (target < 0 || i >= nums.size()) {
            return;
        }

        // PICK nums[i] (if any copies remain)
        if (count.get(nums.get(i)) > 0) {
            cur.add(nums.get(i));
            count.put(nums.get(i), count.get(nums.get(i)) - 1);
            backtrack(nums, target - nums.get(i), cur, i);   // same i → reuse
            count.put(nums.get(i), count.get(nums.get(i)) + 1);
            cur.remove(cur.size() - 1);
        }

        // SKIP nums[i] → move to next unique value
        backtrack(nums, target, cur, i + 1);
    }
}