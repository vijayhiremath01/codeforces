import java.util.* ; 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        // if string is 1 + 3 + 2 it should be a 1 + 2 + 3 
        StringBuilder s2 = new StringBuilder();

        for(char c : s.toCharArray()){
            if(c != '+'){
                s2.append(c);
            }
        }

        char[] arr = s2.toString().toCharArray();

        Arrays.sort(arr);

        StringBuilder result = new StringBuilder();
        for(int i = 0 ; i < arr.length ; i++){
            if (i > 0) result.append('+');
            result.append(arr[i]);
        }

        System.out.print(result);

    }
}