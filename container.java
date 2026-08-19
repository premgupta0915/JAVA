import java.util.ArrayList;
public class container {
    // brute force
    // public static int storewater(ArrayList<Integer> height){
    //     int max = 0;
    //     for(int i=0; i<height.size(); i++){
    //         for(int j=i+1; j<height.size(); j++){
    //             int h = Math.min(height.get(i), height.get(j));
    //             int w = (j-1);
    //             max = Math.max(max, (w * h));
    //         }
    //     }
    //     return max;
    // }


    // two pointer

    public static int storewater(ArrayList<Integer> height){
        int lp = 0;
        int rp = height.size()-1;
        int max = 0;
        while(lp < rp){
            int h = Math.min(height.get(lp), height.get(rp));
            int w = (rp - lp);
            int currwater = h * w;
            max = Math.max(max, currwater);
            if(height.get(lp)<height.get(rp)){
                lp++;
            }else {
                rp--;
            }

        }
        return max;
        
    }
    public static void main(String args[]){
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        System.out.println(storewater(height));

    }
}
