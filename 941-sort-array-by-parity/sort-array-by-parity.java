class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int n = nums.length;
        int[] sd = new int[n];
        int k =0;
        int j = n-1;
        for(int i = 0;i<n;i++){
            if(nums[i]%2==0){
                sd[k]=nums[i];
                k++;
            }else{
                sd[j]=nums[i];
                j--;
            }
        }return sd;
    }
}