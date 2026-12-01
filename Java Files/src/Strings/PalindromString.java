package Strings;
public class PalindromString {
    static void main(String[] args) {
        String s = " mini,mom,dad";
        int i =0 ,j= s.length()-1;
        while(i<=j) {
            if(s.charAt(i) != s.charAt(j)) {
                System.out.println("not palindrom");
            }
            else{
                System.out.println("palindrom");
            }
    }}
}
