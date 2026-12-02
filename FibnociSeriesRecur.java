public class FibnociSeriesRecur
{
    public static void main(String[] args)
    {
        System.out.println(fibRecur(8));
        
    }

    public static long fibRecur(int n)
    {
        if(n <= 1)
        {
            return n;
        }

        long prev = fibRecur(n - 1);
        long beforePrev = fibRecur(n-2);

        long result = prev + beforePrev;

        return result;

    }

}
