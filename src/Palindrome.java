public class Palindrome {

    public static boolean palindrome(String s){
        String normal = new String(s);
        String reversed = new String("");
        for(int i = s.length()-1; i >= 0; i--){
            reversed += s.charAt(i);
        }
        //System.out.println(s);
        //System.out.println(reversed);
        // normal == reversed wouldn't work because they reference to different literals/objects
        // s - String object lives in String Pool because it's a literal
        // reversed and normal - String object lives in heap
        return normal.equals(reversed);
    }

    public static void main(String[] args) {
        System.out.println(palindrome("level"));
        System.out.println(palindrome("Geeks"));
        System.out.println(palindrome("racecar"));

    }
}
