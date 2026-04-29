import java.util.*;
public class Problem3 {
    static boolean implA(int[] completed,int[] pre){
        for(int i=0;i<pre.length;i++){
            boolean f=false;
            for(int j=0;j<completed.length;j++){
                if(pre[i]==completed[j]){f=true;break;}
            }
            if(!f) return false;
        }
        return true;
    }
    static boolean implB(int[] completed,int[] pre){
        Set<Integer> s=new HashSet<>();
        for(int x:completed) s.add(x);
        for(int x:pre) if(!s.contains(x)) return false;
        return true;
    }
    public static void main(String[] args){
        int[] c={1,2,3,4,5};
        int[] p={2,4};
        System.out.println(implA(c,p));
        System.out.println(implB(c,p));
    }
}