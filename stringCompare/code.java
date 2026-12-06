import java.util.* ;
public class code {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String str1 = sc.nextLine();
        String str2 = sc.nextLine();

        int r = str1.compareToIgnoreCase(str2) ;
        if(r < 0){
            System.out.println("-1");
        }
        else if(r > 0){
            System.out.println("1");
        }
        else{
            System.out.println("0");
        }
    }
}