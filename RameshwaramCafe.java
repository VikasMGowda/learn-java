public class RameshwaramCafe
{
    public static void main(String[] args)
    {

    }

    public static void getRequiredSeats()
    {
        int [] arrival = {600,600,601,601,601,615,0616,0616,0617,0617};
        int []departure = new int[arrival.length];
        
        for(int i= 0; i< arrival.length; i++)
        {
            departure[i] = arrival[i];
            int minutes = departure[i] % 100;
            
        }
    }
}
