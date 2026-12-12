class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }
        
        for (int[] op : operations) {
            int index = map.get(op[0]);
            nums[index] = op[1];
            map.put(op[1], index);
        }
        
        return nums;
    }
}