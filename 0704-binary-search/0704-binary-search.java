class Solution{
    public int search(int[] nums, int target){
        int u=0,l=nums.length-1;
        while(u<=l){
            int m = u + (l-u)/2;
            if(target>nums[m])
                u=m+1;
            else if(target<nums[m])
                l=m-1;
            else 
                return m;
        }
        return -1;
    }
}