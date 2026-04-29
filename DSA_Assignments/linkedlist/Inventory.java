class Node{
int id,qty;
String name;
double price;
Node next;
Node(int i,String n,int q,double p){
id=i;name=n;qty=q;price=p;
}
}
public class Inventory{
static Node head;
static void add(int i,String n,int q,double p){
Node t=new Node(i,n,q,p);
t.next=head;
head=t;
}
static double total(){
double sum=0;
Node t=head;
while(t!=null){
sum+=t.qty*t.price;
t=t.next;
}
return sum;
}
public static void main(String[] args){
add(1,"Item1",2,10);
add(2,"Item2",3,20);
System.out.println(total());
}
}