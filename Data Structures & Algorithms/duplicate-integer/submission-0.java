class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> num= new HashSet<>();
        for(int i:nums){
            if(!num.add(i)){
                return true;
            }
        }
        return false;
        
    }
}