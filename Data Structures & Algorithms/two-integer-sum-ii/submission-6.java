class Solution {
    public int[] twoSum(int[] numbers, int target) {
        for(int i = 0; i < numbers.length; i++) {
            int low = i + 1, high = numbers.length - 1;
            int key = target - numbers[i];
            while(low <= high) {
                int mid = low + (high - low) / 2;
                if(numbers[mid] < key) {
                    low = mid + 1;
                } else if(numbers[mid] > key) {
                    high = mid - 1;
                } else {
                    return new int[] {i + 1, mid + 1};
                }
            }
        }
        return new int[0];
    }
}
