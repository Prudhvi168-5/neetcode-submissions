class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set <Integer> ndup=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            ndup.add(nums[i]);
        }
        if(ndup.size()==nums.length){
            return false;
        }
        else{
            return true;
        }
    }
}