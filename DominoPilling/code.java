import java.util.* ; 
public class code {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt(); 
        int n = sc.nextInt();
        
        int area = m * n ; 
        int count = 0 ; 
        int dominoArea = 2 ; 
        while(dominoArea <= area){
            count++ ; 
            dominoArea = dominoArea + 2 ; 
        }
        System.out.println(count);
        sc.close();
    }
}
