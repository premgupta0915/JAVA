import java.util.*;

public class largest{
    public static int largest(int nums[]){
        int max = Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            if(max < nums[i]){
                max = nums[i];
            }
        }
        return max;
    }
    public static void main(String args[]){
        int nums[]={1,2,6,3,5};
        System.out.println(largest(nums));
    }
}