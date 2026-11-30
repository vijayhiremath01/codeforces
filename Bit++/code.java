import java.util.* ; 
public class code {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] operations = new String[n];
        for(int i = 0 ; i < n ; i++){
            operations[i] = sc.next();
        }

        int sum = 0 ; 
        for(int i = 0 ; i < n ; i++){
            String operation = operations[i];
            if(operation.equals("++X") || operation.equals("X++")){
                sum += 1 ; 
            } else {
                sum -= 1 ; 
            }
        }
        System.out.println(sum);
        sc.close();

    }
}