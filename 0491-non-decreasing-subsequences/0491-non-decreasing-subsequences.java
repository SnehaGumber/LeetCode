class Solution {
    public void backtrack(int idx, int[] nums, List<Integer> curr, List<List<Integer>> ans){
        if(curr.size() >= 2){
            ans.add(new ArrayList<>(curr));
        }
        Set<Integer> set = new HashSet<>();
        for(int i=idx; i<nums.length; i++){
            if((curr.size()==0 || nums[i] >= curr.get(curr.size()-1)) && (!set.contains(nums[i]))){
                curr.add(nums[i]);
                backtrack(i+1, nums, curr, ans);
                curr.remove(curr.size()-1);
                set.add(nums[i]);
            }
        }
    }
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        backtrack(0, nums, curr, ans);
        return ans;
    }
}