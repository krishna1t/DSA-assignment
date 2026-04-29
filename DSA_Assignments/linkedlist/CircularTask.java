class Node{
int id;
String name;
Node next;
Node(int i,String n){id=i;name=n;}
}
public class CircularTask{
static Node head;
static void add(int i,String n){
Node n1=new Node(i,n);
if(head==null){head=n1;n1.next=head;return;}
Node t=head;
while(t.next!=head) t=t.next;
t.next=n1;
n1.next=head;
}
static void display(){
if(head==null) return;
Node t=head;
do{
System.out.println(t.id+" "+t.name);
t=t.next;
}while(t!=head);
}
public static void main(String[] args){
add(1,"T1");
add(2,"T2");
display();
}
}