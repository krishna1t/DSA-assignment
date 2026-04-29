class Node{
int id,time;
Node next;
Node(int i,int t){id=i;time=t;}
}
public class RoundRobin{
static Node head;
static void add(int i,int t){
Node n=new Node(i,t);
if(head==null){head=n;n.next=head;return;}
Node temp=head;
while(temp.next!=head) temp=temp.next;
temp.next=n;
n.next=head;
}
static void run(int q){
Node t=head;
do{
if(t.time>0){
int exec=Math.min(q,t.time);
t.time-=exec;
System.out.println(t.id+" "+exec);
}
t=t.next;
}while(t!=head);
}
public static void main(String[] args){
add(1,5);
add(2,3);
run(2);
}
}