import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Fast I/O
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        
        // Read the entire line and parse the integer
        String line = br.readLine();
        if (line != null) {
            long n = Long.parseLong(line.trim()); // Use long to prevent overflow if n is large
            
            if (n % 2 == 0) {
                pw.println(n / 2);
            } else {
                pw.println(-(n + 1) / 2);
            }
        }
        
        pw.flush();
    }
}