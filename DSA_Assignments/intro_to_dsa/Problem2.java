import java.util.*;
public class Problem2 {
    static boolean linear(String[] a,String target){
        for(int i=0;i<a.length;i++) if(a[i].equals(target)) return true;
        return false;
    }
    static boolean binary(String[] a,String target){
        int l=0,r=a.length-1;
        while(l<=r){
            int m=(l+r)/2;
            int c=a[m].compareTo(target);
            if(c==0) return true;
            else if(c<0) l=m+1;
            else r=m-1;
        }
        return false;
    }
    static boolean hash(Set<String> s,String target){
        return s.contains(target);
    }
    public static void main(String[] args){
        String[] a={"a","b","c","d","e"};
        Arrays.sort(a);
        Set<String> s=new HashSet<>(Arrays.asList(a));
        System.out.println(linear(a,"c"));
        System.out.println(binary(a,"c"));
        System.out.println(hash(s,"c"));
    }
}