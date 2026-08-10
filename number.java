public class number 
{
   public static void main(String[] args)
   {
       int arr[]={2,4,4,4,4,4,4,4,4,4,4,4,4};
       int maj = arr.length;
       for(int i=0;i<maj;i++)
       {
              int count=0;
              for(int j=0;j<maj;j++)
              {
                if(arr[i]==arr[j])
                {
                     count++;
                    // break;
                  //  System.out.println("count of "+arr[i]+" is : "+count);
                }
                //System.err.println(count);
              }
              if(count>=4)
              {
                System.out.println("majority element is : "+arr[i]);
                break;
              }
       }
   } 
}
