import java.util.HashSet;
public class uniqarr 
{
    public static void main(String[] args) 
    {
        int[] arr = {1,2, 2, 4};
        HashSet<Integer> set = new HashSet<>();
        int sum = 0;
        for (int num : arr) 
        {
            set.add(num);
        }
        //System.out.println(num);
        for (int num : set) 
        {
            sum += num;
        }

        System.out.println(sum);
    }
}
