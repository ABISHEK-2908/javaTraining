public class selectionsort 
{
    public static void main(String[] args) 
    {
        int arr[]={2,3,5,1,6,30,24};
       
       for(int z=0;z<arr.length;z++)
       System.out.print("original array: " + arr[z] );
        int size = arr.length;
        
        for(int i=0;i<size-1;i++)
        {
            int minindex=i;
            for(int j=i+1;j<size;j++)
            {
                if(arr[j]<arr[minindex])
                {
                    minindex=j;
                }
            }
            int temp=arr[minindex];
            arr[minindex]=arr[i];
            arr[i]=temp;
            System.out.println();
        }
        System.out.println("Sorted array:");
        for(int i=0;i<size;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
