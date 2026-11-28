class Solution {
    public int dominantIndex(int[] nums) {
        int lar=-1;
        int sec=-1;
        int j=-1;
       for (int i=0;i<nums.length;i++){
        if(nums[i]>lar){
            lar=nums[i];
            j=i;
        }
        
       } 
       for(int i=0;i<nums.length;i++){
            if (j==i) continue;
            if (lar>=2*nums[i]){
                continue;
            }
            else{return -1;}

        }
return j;
    }
}