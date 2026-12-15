class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<Integer> subset = new ArrayList<>();
        Arrays.sort(candidates);

        backtrack(candidates, 0, target, 0, subset);
        return res;
    }

    private void backtrack(int[] nums, int index, int target, int sum, List<Integer> subset) {
        if (sum > target) {
            return;
        }
        if (sum == target) {
            res.add(new ArrayList<>(subset));
            return;
        }
        if (index >= nums.length) {
            return;
        }
        int val = nums[index];
        subset.add(val);

        backtrack(nums, index+1, target, sum + val, subset); 
        subset.remove(subset.size() - 1);
        for(int i =index;i<nums.length;i++){
            if(nums[i]!=nums[index]){
                index=i-1;
                break;
            }
        }
        backtrack(nums, index+1, target, sum, subset); 
    }
}
