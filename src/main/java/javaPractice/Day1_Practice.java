package javaPractice;

import java.util.HashMap;
import java.util.Map;

public class Day1_Practice {

    public static void main(String[] args)
    {
//        System.out.println("Helloooo SUKHADA");

// -----------------1] reverse string------------------------------------------
//        String str1="Automation";
//        String str2="";
//        int i;
//
//        for(i=str1.length()-1;i>=0;i--)
//        {
//            str2+=str1.charAt(i);
//        }
//        System.out.println(str2);
//----------------------------------------------------------------------------

// -----------------2] Check Palindrome------------------------------------------
//        String str1="Madam";
//        String str2="";
//        int i;
//        for(i=str1.length()-1;i>=0;i--)
//        {
//            str2+=str1.charAt(i);
//        }
////        if(str1==str2) ---- checks memory address
////        if(str1.equals(str2)) ---- checks exact alphabets... M!=m
//        if (str1.equalsIgnoreCase(str2)) //here M==m/ m==M
//        {
//            System.out.println("Palindrom");
//        }
//        else
//        {
//            System.out.println("Not a Palindrom");
//        }
//----------------------------------------------------------------------------

// -----------------3] Character Frequency Count------------------------------------------
        String str1 = "programming";
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str1.length(); i++) {
            char ch = str1.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1); // आधी असेल तर +1 करा
            } else {
                map.put(ch, 1); // पहिल्यांदाच आले तर 1 टाका
            }
        }
//        System.out.println(map);
//----------------------------------------------------------------------------

// -----------------4] Find Duplicate Characters------------------------------------------
//        String str1 = "programming";
//        for(Map.Entry<Character,Integer> entry : map.entrySet()) {
//            if (entry.getValue()>1)
//            {
//                System.out.print(entry.getKey() + ", ");
//            }
//        }
//
//        System.out.println();
//
//        for (Character key : map.keySet())
//        {
//            if (map.get(key)>1)
//            {
//                System.out.print(key + ", ");
//            }
//        }
//----------------------------------------------------------------------------
// -----------------5] Reverse Each Word in a Sentence-----------------------
        String str = "Java Selenium Framework";
        String str3="";
        String[] words = str.split(" ");
        for(String word : words)
        {
            for (int i = word.length() - 1; i >= 0; i--)
            {
                str3 += word.charAt(i);
            }
            str3 += " "; // प्रत्येक शब्दानंतर स्पेस देण्यासाठी
        }
        System.out.println(str3);

//----------------------------------------------------------------------------

    }
}
