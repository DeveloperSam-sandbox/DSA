import java.util.*;
class SumOfSubArrayOfSizeK
{

    public static void main(String[] args) {
        
        int[] array = {1,2,3,4,5,6};
        int k =3;
        List<Integer> output = new ArrayList<Integer>();

        int start =0, end =0,sum =0;

        while(end < array.length)
        {
            sum = sum + array[end];

            if((end-start)+1 < k)
            {
                end++;
            }
            else
            {
                
                output.add(sum);
                sum = sum -array[start];
                start++;
                end++;

            }
        }

        for(Integer res:output)
        {
            System.out.println(res);
        }


    }
}