class Solution {
    public boolean canAliceWin(int[] nums) {
        int sum=0;
        int sum1=0;
        int sum2=0;
        for(int i=0; i<nums.length; i++){
            sum+=nums[i];
        }
        for(int i=0; i<nums.length; i++){
            if(nums[i]<10) sum1+=nums[i];
            if(nums[i]<100) sum2+=nums[i];
        }
        if(sum2>sum1) sum2-=sum1;
        sum-=Math.max(sum1, sum2);
        int result=Math.max(sum1, sum2);
        return result>sum;
    }
}