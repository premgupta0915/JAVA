public class knight {

    public static void print(int board[][], int n){
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static boolean issafe(int x, int y, int board[][], int n){
        if(x<0 || x>=n){
            return false;
        }
        if(y<0 || y>=n){
            return false;
        }
        if(board[x][y]!=-1){
            return false;
        }
        return true;
    }

    public static boolean solve(int x, int y, int move, int board[][], int n){
        int dx[] = {-2,-2,2,2,-1,-1,1,1};
        int dy[] = {-1,1,-1,1,-2,2,-2,2};
        board[x][y]=move;
        if(move == n*n-1){
            return true;
        }
        
        for(int k=0; k<8; k++){
            int nx = x+dx[k];
            int ny = y+dy[k];
            if(issafe(nx,ny,board,n)){
                if(solve(nx,ny,move+1,board,n)){
                    return true;
                }
            }
        }
        board[x][y]=-1;
        return false;

    }

   

    
    public static void main(String args[]){
        int n = 5;
        int board[][]= new int[n][n];

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                board[i][j]=-1;
            }
        }
        if(solve(0,0,0,board,n)==false){
            System.out.println("doesnt exists");

            
        }else {
            print(board,n);
        }
    }
}
