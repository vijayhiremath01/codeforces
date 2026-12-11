import java.util.*;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int count = 0 ; 

        while(n > 0 && count < k){
            if(n % 10 == 0){
                n = n / 10 ; 
                count++ ; 
            }else {
            n -= 1 ; 
            count++ ; 
            }
        }
        System.out.println(n);
    }
}