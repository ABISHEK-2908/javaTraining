public class kth
{
	public static void main(String[] args) 
	{
	    int kth=3;
		int[] arr={10,6,8,4,7,12,9,18,95,123};
		int size=arr.length;
		//System.out.print(size);
		
		//System.out.print(max);
		
		for(int j=0;j<kth;j++)
		{
    		for (int index=1;index<size;index=index+1) 
    		{
        		if(arr[j]<arr[index])
        		{
        		    int max=arr[j];
        		    arr[j]=arr[index];
        		    arr[index]=max;
        		}
        		//System.out.println(max+" "+arr[index]);
    		}
    		
    		
    		//System.out.print(arr[j]);
		}
		System.out.print(arr[kth-1]);
		
	}
}