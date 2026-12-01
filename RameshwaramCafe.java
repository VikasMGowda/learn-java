import java.util.Arrays;

public class RameshwaramCafe
{
    public static void main(String[] args)
    {
        int seats = getRequiredSeats();

        System.out.println("Minimum seats required = " + seats);
    }

    public static int getRequiredSeats()
    {
        int[] arrival = {600, 600, 601, 601, 601,615, 616, 616, 617, 617};

        int[] departure = new int[arrival.length];

        // Calculate departure time (15 minutes later)
        for(int i = 0; i < arrival.length; i++)
        {
            int hours = arrival[i] / 100;
            int minutes = arrival[i] % 100;

            minutes += 15;

            if(minutes >= 60)
            {
                hours++;
                minutes -= 60;
            }

            departure[i] = hours * 100 + minutes;
        }

        Arrays.sort(arrival);
        Arrays.sort(departure);

        int currentCount = 0;
        int maxSoFar = 0;

        int i = 0;
        int j = 0;

        while(i < arrival.length)
        {
            if(arrival[i] < departure[j])
            {
                currentCount++;

                maxSoFar = Math.max(currentCount, maxSoFar);

                i++;
            }
            else
            {
                currentCount--;
                j++;
            }
        }

        return maxSoFar;
    }
}
