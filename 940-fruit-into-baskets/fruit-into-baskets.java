class Solution {
    public int totalFruit(int[] fruits) {
        int left=0,right=0;
        int n=fruits.length;
        int max=0;
        Map<Integer, Integer> set=new HashMap<>();
        while(right<n){
            set.put(fruits[right],set.getOrDefault(fruits[right],0)+1);
            while(set.size()>=3){
                set.put(fruits[left],set.get(fruits[left])-1);
                if(set.get(fruits[left])==0)set.remove(fruits[left]);
                left++;
            }
            max=Math.max(max,right-left+1);
            right++;
        }
        return max;
    }
}