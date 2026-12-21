class Solution {
    public long extremumRatioSum(int[] nums) {
        int[] a=nums;
        long ans=0;
        int count=1;
        for(int i=1;i<a.length;i++){
            if(a[i]==a[i-1]){
                count++;
            }
            else{
                ans+=(long)count*(count+1)/2;
                count=1;
            }
        }
        ans+=(long)count*(count+1)/2;
        return ans;
    }
}