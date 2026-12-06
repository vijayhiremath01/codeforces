import java.util.Scanner ; 
public class Main{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();   

        int countLower = 0 ; 
        int countUpper = 0 ; 

        for(int i = 0 ; i < s.length() ; i++){
            if(Character.isLowerCase(s.charAt(i))){
                countLower++ ; 
            } else {
                countUpper++ ; 
            }
        }

        if(countLower >= countUpper){
            System.out.println(s.toLowerCase());
        } else {
            System.out.println(s.toUpperCase());
        }

        sc.close();

    }
}