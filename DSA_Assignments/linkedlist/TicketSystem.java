class Node{
int id;
String name;
Node next;
Node(int i,String n){id=i;name=n;}
}
public class TicketSystem{
static Node head;
static void add(int i,String n){
Node node=new Node(i,n);
if(head==null){head=node;node.next=head;return;}
Node t=head;
while(t.next!=head) t=t.next;
t.next=node;
node.next=head;
}
static int count(){
if(head==null) return 0;
int c=0;
Node t=head;
do{c++;t=t.next;}while(t!=head);
return c;
}
public static void main(String[] args){
add(1,"A");
add(2,"B");
System.out.println(count());
}
}