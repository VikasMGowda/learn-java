
import java.util.HashMap;

public class AnagramUsingHashMap
{
    public static void main(String[] args)
    {
        String str1 = "Silenting";
        String str2 = "Listen";
        isanagram(str1, str2);
    }

    public static boolean  isanagram(String str1, String  str2)
    {
        boolean  result = true;

        HashMap<Character,Integer>str1Map = new HashMap<>();
        HashMap<Character,Integer>str2Map = new HashMap<>();

        for(int i = 0 ; i< str1.length(); i++)
        {
            Character ch = str1.charAt(i);
            if(str1Map.containsKey(ch))
            {
                Integer count = str1Map.get(ch);
                count++;
                str1Map.put(ch,count);
            }
            else
            {
                str1Map.put(ch, 1);
            }
        }

        for(Character ch : str1Map.keySet())
        {
            System.out.println(ch + " " + str1Map.get(ch));
        }
        return result;
    }
}
