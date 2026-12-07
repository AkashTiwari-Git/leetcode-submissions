class Solution {
    public int minimumMountainRemovals(int[] nums) {
        int n = nums.length;
        int[] dp_i = solve(nums);
        reverse(nums);
        int[] dp_d = solve(nums);
        int max = 0;
        
        for (int i = 0; i < n; i++) {
            int left = dp_i[i];
            int right = dp_d[n - 1 - i];
            if (left > 1 && right > 1) {
                max = Math.max(max, left + right - 1);
            }
        }

        return n-max;
    }

    private static void reverse(int nums[]){
        int left = 0, right = nums.length - 1;

        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }

    private static int[] solve(int[] nums){
        int n = nums.length;

        int[] dp_i = new int[n];
        Arrays.fill(dp_i, 1);
        for (int i = 0; i < n; i++){
            for (int j = 0; j < i; j++){
                if (nums[i] > nums[j] && 1 + dp_i[j]>dp_i[i] ){
                    dp_i[i] = 1+dp_i[j];
                }
            }
        }
        return dp_i;
    }
}