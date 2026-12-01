class Solution {
    public int[] twoSum(int[] numbers, int target) {
        for(int i = 0; i < numbers.length; i++) {
            int j = binarySearch(numbers, i + 1, numbers.length - 1, target - numbers[i]);
            if(j != -1) {
                return new int[] {i + 1, j + 1};
            }
            
        }
        return new int[0];
    }
        

    private static int binarySearch(int[] numbers, int low, int high, int target) {
        int mid = low + (high - low) / 2;
        if(low > high) { 
            return -1;
        } else if(numbers[mid] > target) {
            return binarySearch(numbers, low, mid - 1, target);
        } else if(numbers[mid] < target) {
            return binarySearch(numbers, mid + 1, high, target);
        } else {
            return mid;
        }
    }
}
