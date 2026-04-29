import java.util.*;
public class SlidingWindowMax{
public static void main(String[] args){
int[] a={1,3,-1,-3,5,3,6,7};
int k=3;
Deque<Integer> d=new ArrayDeque<>();
for(int i=0;i<a.length;i++){
while(!d.isEmpty()&&d.peek()<i-k+1) d.poll();
while(!d.isEmpty()&&a[d.peekLast()]<a[i]) d.pollLast();
d.offer(i);
if(i>=k-1) System.out.print(a[d.peek()]+" ");
}
}
}