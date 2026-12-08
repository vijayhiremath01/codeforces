import java.util.* ;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int elephantMove = 5 ;
        
        if(n % elephantMove == 0){
            System.out.println(n / 5 );
        } else {
            System.out.println(n / 5 + 1);
        }
        
    }
}