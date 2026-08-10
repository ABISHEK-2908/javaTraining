public class maxpro 
{
    public static void main(String[] args) 
    {
        int[] arr = {1, 4, 3, 6, 7,0};    
        int max1 = 0;
        int max2 = 0;
        for (int num=0; num < arr.length; num++) 
        {
            if (arr[num] > max1) 
            {
                max2 = max1; 
                max1 = arr[num];  
            } 
            else if (arr[num] > max2) 
            {
                max2 = arr[num];  
            }
        }
        System.out.println(max1 * max2);
    }
}
