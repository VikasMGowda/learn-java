
import java.util.Arrays;

public class PrintDulicateValues
{
    public static void main(String[] args)
    {
        int[] arr = {0, 2, 6, 1, 6, 3};

        int[] result = printDuplicates(arr);

        System.out.println(Arrays.toString(result));
    }

    public static int[] printDuplicates(int[] arr)
    {
        Arrays.sort(arr);

        int[] duparr = new int[arr.length];
        int index = 0;

        int i = 0;
        int j = 1;

        while(i < arr.length && j < arr.length)
        {
            if(arr[i] == arr[j])
            {
                if(index == 0 || duparr[index - 1] != arr[i])
                {
                    duparr[index] = arr[i];
                    index++;
                }

                i = j;
                j++;
            }
            else
            {
                i = j;
                j++;
            }
        }

        return Arrays.copyOf(duparr, index);
    }

}
