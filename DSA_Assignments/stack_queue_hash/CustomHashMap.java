import java.util.*;
class CustomHashMap{
static class Node{
int k,v;
Node next;
Node(int k,int v){this.k=k;this.v=v;}
}
Node[] arr=new Node[10];
int hash(int k){return k%10;}
void put(int k,int v){
int i=hash(k);
Node n=new Node(k,v);
n.next=arr[i];
arr[i]=n;
}
int get(int k){
int i=hash(k);
Node t=arr[i];
while(t!=null){
if(t.k==k) return t.v;
t=t.next;
}
return -1;
}
}
public class CustomHashMapTest{
public static void main(String[] args){
CustomHashMap m=new CustomHashMap();
m.put(1,10);
System.out.println(m.get(1));
}
}