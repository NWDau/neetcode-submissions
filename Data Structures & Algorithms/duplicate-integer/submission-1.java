class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> emptySet = new HashSet<>();

        for (int i = 0; i < nums.length; i++){
            if (emptySet.contains(nums[i])){
                return true;
            }
            emptySet.add(nums[i]);

        }
        return false;
    }
}