public class maxcount 
{
    public static void main(String[] args) 
    {     
        int n =5;
        int arr[] = {1,2,3,4,5};
        int dig = arr.length;
        int count =0;
        for(int i=0;i<dig;i++)
        {
           int c =0;
           for(int j=0;j<dig;j++)
           {
               if(arr[j]==i)
               {
                   c++;
               }
           }
           if(c>count)
           {
               count = c;
           }
        }
        System.out.println("Maximum count: " + count);
    }
}
