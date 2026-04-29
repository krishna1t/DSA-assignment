import java.util.*;
public class StockSpan{
public static void main(String[] args){
int[] p={100,80,60,70,60,75,85};
Stack<Integer> s=new Stack<>();
int[] span=new int[p.length];
for(int i=0;i<p.length;i++){
while(!s.isEmpty()&&p[s.peek()]<=p[i]) s.pop();
span[i]=s.isEmpty()?i+1:i-s.peek();
s.push(i);
}
System.out.println(Arrays.toString(span));
}
}