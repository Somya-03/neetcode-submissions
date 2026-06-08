class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr = new int[2];
        Map<Integer, Integer> hmap = new HashMap<>();
        int flag = 0;
        for(int i=0;i<nums.length;i++){
            if(hmap.containsKey(target-nums[i])){
                arr[0] = hmap.get(target-nums[i]);
                arr[1] = i;
                break;
            } else {
                hmap.put(nums[i],i);
            }
        }
        
        return arr;
    }
}
