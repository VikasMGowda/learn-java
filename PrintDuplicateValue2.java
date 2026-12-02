public class PrintDuplicateValue2
{
    public static void main(String[] args)
    {
        int[] numbers ={3,2,0,2,4,1};

        printDuplicates2(numbers);
        System.out.println(containsDuplicate(numbers));
        checkIsVisited(numbers);
    }
    
    public static void printDuplicates2(int[] numbers)
    {
        int[] frequency = new int[numbers.length+1];

        for(int i = 0; i<numbers.length; i++)
        {
            int value = numbers[i];
            frequency[value] = frequency[value]+1;
        }

        for(int i=0; i<frequency.length; i++)
        {
            if(frequency[i] > 1)
            {
                System.out.println("duplicate is : " + i +" " + "frequency is :" + frequency[i]);
            }
        }
    }


    public static boolean containsDuplicate(int[] numbers)
    {
        int[] frequency = new int[numbers.length + 1];

        for(int i = 0; i < numbers.length; i++)
        {
            int value = numbers[i];

            frequency[value]++;

            if(frequency[value] > 1)
            {
                return true;
            }
        }

        return false;
    }

    public static void checkIsVisited(int[] numbers)
    {
    
        for(int i=0; i<numbers.length; i++)
        {
            int values = Math.abs(numbers[i]);

            if(numbers[values] < 0)
            {
                System.out.println(values);
            }
            else
            {
                numbers[values] = numbers[values]* -1;
            }
        }
    }
}

