class Solution {
    public int[] twoSum(int[] numbers, int target) {
        var map = new HashMap<Integer, Integer>();
        for(int i = 0; i < numbers.length; i++) {
            if(map.containsKey(target - numbers[i])) {
                int j = target - numbers[i];
                return new int[] {Math.min(i + 1, map.get(j) + 1), Math.max(i + 1, map.get(j) + 1)};
            } 
            map.put(numbers[i], i);
        }
        return new int[0];
    }
}
