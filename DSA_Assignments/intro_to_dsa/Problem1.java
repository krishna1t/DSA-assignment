import java.util.*;
public class Problem1 {
    static double algorithmA(int[] t){
        int total=0;
        for(int i=0;i<t.length;i++) total+=t[i];
        return (double)total/t.length;
    }
    static double algorithmB(int[] t){
        double sum=t[0];
        for(int i=1;i<t.length;i++) sum+=t[i];
        for(int i=0;i<t.length;i++) sum=sum/t.length;
        return sum;
    }
    public static void main(String[] args){
        int[] t={20,25,22,24,21};
        System.out.println(algorithmA(t));
        System.out.println(algorithmB(t));
    }
}