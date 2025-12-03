public class Anagram {

    public static boolean anagram(String str1, String str2){
        if(str1.length() != str2.length()) return false; // anagrams have to be equal in character length

        int[] alphabetCount = new int[26];
        for(int i = 0; i < str1.length(); i++){
            alphabetCount[str1.charAt(i) - 'a'] += 1; // 'a' = 97, 'b' = 98, 'c' = 99...
            alphabetCount[str2.charAt(i) - 'a'] -= 1;
            // It works in such way that [str1.charAt(i) - 'a'] gives out a number
            // if str1.charAt(i) is a, we will get 0. Thus, at the alphabetCount[0] += 1.
            // if str1.charAt(i) is b, we will get 1. Thus, at the alphabetCount[1] +=1
            // The "alphabetCount[str2.charAt(i) - 'a']-= 1" removes one
            // So, if all the 26 indexes have a value of 0, then str1 and str2 are anagrams
            //
            // This method is from ChatGPT, but now I've learned that chars can be converted
            // to Unicode/ASCII values.
        }

        for(int i = 0; i < 26; i++){
            //System.out.println(alphabetCount[i]);
            if(alphabetCount[i] != 0) return false;
            // if even one index isn't equal to 0, we can return false. No need for further checking!
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(anagram("abcd", "acbd"));
        System.out.println(anagram("level", "elvel"));
        System.out.println(anagram("abcd", "njhl"));
        System.out.println(anagram("abcde", "abcd"));
    }
}
