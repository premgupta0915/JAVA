public class secondlargest{

    public static int sl(int nums[]){
        int second = Integer.MIN_VALUE;
        int largest = nums[0];
        for(int i=1; i<nums.length; i++){
            if(nums[i]>largest){
                second = largest;
                largest = nums[i];  
            }else if (nums[i]>second && nums[i] != largest){
                second = nums[i];
            }
        }
        return second;
    }
    public static void main(String args[]){
        int nums[]={10,10,10};
        int result = sl(nums);
        if(result ==  Integer.MIN_VALUE){
            System.out.println("no second largest");
        }else{
            System.out.println("second largest element is "+ result);
        }
    }
}