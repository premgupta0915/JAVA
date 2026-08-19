public class tiling {
    public static int tiling(int n){ // board 2 x n;
        if(n==0 || n==1){
            return 1;
        }
        //kaam
        //vertical choice
        int fnm1 = tiling(n-1);

        //horizontal
        int fnm2 = tiling(n-2);

        int tot = fnm1 + fnm2;
        return tot;


    }    
     public static void main(String args[]){
        System.out.println(tiling(3));

    }
    
}
