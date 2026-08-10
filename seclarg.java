import java.util.Arrays;
public class seclarg 
{
    public static void main(String[] args) 
    {
        int[] arr={3,5,2,7,8};
        int firstlarge =0;
       // int seclarge =0;
        Arrays.sort(arr);
        //System.out.println(arr);
        for(int i=arr.length;i<=0;i++)
        {
           firstlarge=arr[i];
         }
         System.out.println(firstlarge+"");
   }
 }
    

