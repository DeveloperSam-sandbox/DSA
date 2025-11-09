import java.util.*;
class FindNegativeElementOfSubarrayOfSizeK
{
    public static void main(String[] ar)
    {
        ArrayList<Integer> al = new ArrayList<Integer>();

        int[] array = {-5,-3,4,5,-1,-2};
        int k = 3;
       int start =0, end =0;
        
        while(end < array.length)
        {
           if((end - start)+1 < k)
           {
              end++;
           }
           else
           {
            for(int i=start; i<=end;i++)
            {
                if(array[i]<0)
                {
                     al.add(array[i]);
                }
            }
             start++;
           end++;

           }
          

        }
                   for(int ans:al)
           {
            System.out.println(ans);
           }
    }
}