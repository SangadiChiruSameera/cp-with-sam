import java.util.*;
public class AStonesOnTheTable {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String str=sc.next();
        if(str==""){System.out.println(0);}
        char start=str.charAt(0);
        int i=1;
        int count=0;
        while(i<n){
            while(i<n && str.charAt(i)==start){
                i++;
            }
            if(i<n){
            start=str.charAt(i);
            count++;}
        }
        System.out.println(n-count-1);
    }
}
