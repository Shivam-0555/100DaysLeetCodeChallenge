class Solution {
    static void generated(List<List<Integer>>result,int nums[],int index,List<Integer>current){
        //Base Case
        if(index == nums.length){
          result.add(new ArrayList<>(current));
          return ;
        }
      //include
      current.add(nums[index]);
      generated(result,nums,index+1,current);
      current.remove(current.size()-1);
      //exclude
       generated(result,nums,index+1,current);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        generated(result, nums, 0, current);
        return result;
    }
}