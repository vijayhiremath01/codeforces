import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int bear = sc.nextInt();
        int bigBrother = sc.nextInt();

        int yearCount = 0 ; 
        while(bear <= bigBrother){
            bear = bear * 3 ; 
            bigBrother *= 2 ; 
            yearCount++ ; 
        }

        System.out.println(yearCount);
    }
}