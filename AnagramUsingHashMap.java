import java.util.HashMap;

public class AnagramUsingHashMap
{
    public static void main(String[] args)
    {
        String str1 = "Silentence";
        String str2 = "Listen";
        isanagram(str1, str2);

        boolean res = isanagram(str1, str2);

        if (res == true)
            {
                System.out.println("Anagram");
            }
            else if(res == false)
            {
                System.out.println("Not an Anagram");
            }
    }

    public static boolean  isanagram(String str1, String  str2)
    {
        boolean  result = true;

        HashMap<Character,Integer>str1Map = new HashMap<>();
        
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

        
        for(int i = 0 ; i< str2.length(); i++)
        {
            Character ch = str2.charAt(i);
            if(!str1Map.containsKey(ch))
            {
                result = false;
                break;
            }
            else
            {
                Integer count = str1Map.get(ch);
                count--;
                str1Map.put(ch, count);
            }
        }
        if(result == true)
        {
        for(Character ch : str1Map.keySet())
        {
            Integer count = str1Map.get(ch);
            if(count != 0)
            {
                result = false;
                break;
            }
        }
    }

        return result;
    }
}
