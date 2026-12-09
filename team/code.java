import java.util.* ; 
public class code {
    public static void main(String[] args) {
    
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] mat = new int[n][3];

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < 3 ; j++){
                mat[i][j] = sc.nextInt();
            }
        }

        int count = 0 ; 
        int[] rowSums = new int[n];
        for(int i = 0 ; i < n ; i++){
            int sum = 0 ; 
            for(int j = 0 ; j < 3 ; j++){
                sum = sum + mat[i][j]; 
            }
            rowSums[i] = sum ;
            if(rowSums[i] >= 2){
                count++ ; 
            }
        }
        System.out.println(count);
        sc.close();

    }
}