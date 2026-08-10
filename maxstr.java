 public class maxstr {
    public static char findFirstRepeating(String s) {
        if (s == null || s.isEmpty()) {
            return '\0';
        }
        int[] counts = new int[256];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i)]++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (counts[s.charAt(i)] > 1) {
                return s.charAt(i);
            }
        }

        return '\0'; 
    }

    public static void main(String[] args) {
        String ip = "striing";
        char op = findFirstRepeating(ip);
        System.out.println("op: " + op); // Output: r
    }
} 
    
