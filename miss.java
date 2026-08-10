public class miss { 
    public static void main(String[] args) 
    {
        int[] arr = {1, 2, 3, 5, 6, 7}; 
        int n = arr.length + 1; 
        int sum = 0; 
        int sum2 = 0; 
        for(int i = 0; i < arr.length; i++) 
       { 
            sum += arr[i]; 
      } 
        for (int i = 1; i <= n; i++) 
        { 
            sum2 += i; 
        } 
        System.out.println("Missing number is: " + (sum2 - sum)); 
    }
}
