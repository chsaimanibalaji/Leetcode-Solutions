class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list=new ArrayList<>();
        ArrayList<Integer> temp=new ArrayList<>();
        backtrack(list,nums,temp);
        return list;
    }
    void backtrack(List<List<Integer>> list,int[] nums,ArrayList<Integer> temp){
        if(temp.size()==nums.length){
            list.add(new ArrayList<>(temp));
        }
        for(int i=0;i<nums.length;i++){
            if(temp.contains(nums[i])){
                continue;
            }
            temp.add(nums[i]);
            backtrack(list,nums,temp);
            temp.remove(temp.size()-1);
        }
    }
}