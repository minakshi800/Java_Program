package Arraayy;
public class SearchInarray {
    static void main(String[] args) {
        int[] an = {4,23,1,5,6,7};
        int x =9;
        print(an,x);
    }
    public static void print(int[] an ,int x){
        for(int i =0; i<an.length;i++){
            if(an[i]==x) System.out.println("found");
            else System.out.println("not found ");
           return;
        }
    }
}
