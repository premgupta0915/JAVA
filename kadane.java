class kadane{

    public static void kadane(int nums[])
    {
        int curr = 0;
        int max = Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            curr = curr + nums[i];
            if(curr < 0){
                curr = 0;
            }
            max = Math.max(max,curr);
            
        }
        System.out.println("kadanses algo max subarray is "+max);
    }
    public static void main(String args[]){
        int nums[] = {-2,-3,4,-1,-2,1,5,-3};
        kadane(nums);
    }
}