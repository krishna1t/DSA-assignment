import java.util.*;
public class PairSum{
public static void main(String[] args){
int[] a={1,4,45,6,10,8};
int k=16;
Set<Integer> s=new HashSet<>();
boolean f=false;
for(int x:a){
if(s.contains(k-x)){f=true;break;}
s.add(x);
}
System.out.println(f);
}
}