public class RecursionDP
{
    public static void main(String[] args)
    {
    
        printNumbersIncre(5);

        System.out.println("Fibonacci: " + fibonciSeries(3));

        int num = 5;
        long[] memo = new long[num + 1];
        System.out.println("Fibonacci Memo: " + fibonciSeriesMemo(num, memo));

        System.out.println("stair Climb :" + stairsClimb(5));

        int step = 3;

        int[] memo1 = new int[step+1];
        System.out.println("Stairclimb Mem0 :" + stairsClimbMemo(step, memo1));

        


    }
    

    public static void printNumbersIncre(int max)
    {
        if(max == -1)
            return;

        System.out.println(max);

        printNumbersIncre(max - 1);

        System.out.println(max);


    }

    public static long fibonciSeries(int num)
    {
        if(num <= 1)
            return num;


        long preivous = fibonciSeries(num - 1);
        long beforePevious = fibonciSeries(num - 2);
        
        long result  = preivous + beforePevious;

        return result;
    }

    public static long fibonciSeriesMemo(int num , long[] memo)
    {
        if(num <= 1)
            return num;

        if(memo[num] != -1)
        return memo[num];

        long preivous1 = fibonciSeriesMemo(num -1, memo);
        long beforePevious1 = fibonciSeriesMemo(num -2, memo);

        long result = preivous1 + beforePevious1;

        memo[num] = result;
        
        return result;
    }

    public static int stairsClimb(int step)
    {
        if(step <= 1)
            return 1;

        int oneStep = stairsClimb(step -1);
        int twoStep = stairsClimb(step -2);

        int destination = oneStep + twoStep;

        return destination;
    }

    public static int stairsClimbMemo(int step, int[] memo)
    {
        if(step <= 1)
            return 1;

        if(memo[step] != -1)
        return memo[step];

        int oneStep1 = stairsClimbMemo(step -1, memo);
        int twoStep1 = stairsClimbMemo(step -2, memo);

        int destination = oneStep1 + twoStep1;

        memo [step] = destination;

        return destination;
    }
}
