class Solution {
    static void generated(List<List<Integer>> result,int nums[],int index,List<Integer> current){
       result.add(new ArrayList<>(current));
       for(int i = index;i<nums.length;i++){
        if(i > index && nums[i] == nums[i-1]){
            continue;
        }
        current.add(nums[i]);
       generated(result, nums, i+1, current);
       current.remove(current.size()-1);
       }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>>result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        generated(result, nums, 0, current);
        return result;
    }
}