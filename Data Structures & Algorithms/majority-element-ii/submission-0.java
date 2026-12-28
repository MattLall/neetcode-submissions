class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int target = nums.length / 3;
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> out = new ArrayList<>();

        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
            if (map.get(i) > target && !out.contains(i)) {
                out.add(i);
            }
        }
        return out;
    }
}