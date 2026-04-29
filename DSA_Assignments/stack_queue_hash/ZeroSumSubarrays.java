import java.util.*;
public class ZeroSumSubarrays{
public static void main(String[] args){
int[] a={1,-1,2,-2,3};
Map<Integer,Integer> m=new HashMap<>();
int sum=0,count=0;
m.put(0,1);
for(int x:a){
sum+=x;
if(m.containsKey(sum)) count+=m.get(sum);
m.put(sum,m.getOrDefault(sum,0)+1);
}
System.out.println(count);
}
}