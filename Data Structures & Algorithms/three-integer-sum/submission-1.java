class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        var count = new HashMap<Integer, Integer>();
        for(var n : nums) {
            count.put(n, count.getOrDefault(n, 0) + 1);
        }
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0; i < nums.length - 1; i++) {
            count.put(nums[i], count.get(nums[i]) - 1);
            if(i > 0 && nums[i] == nums[i - 1]) continue;
            for(int j = i + 1; j < nums.length; j++) {
                count.put(nums[j], count.get(nums[j]) - 1);
                if(j > i + 1 && nums[j] == nums[j - 1]) continue;
                var target = -(nums[i] + nums[j]);
                if(count.getOrDefault(target, 0) > 0) {
                    result.add(Arrays.asList(nums[i], nums[j], target));
                }
            }
            for(int j = i + 1; j < nums.length; j++) {
                count.put(nums[j], count.get(nums[j]) + 1);
            }
        }
        return result;
    }
}
