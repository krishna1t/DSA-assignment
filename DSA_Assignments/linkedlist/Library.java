class Node{
String title,author;
int id;
boolean avail;
Node prev,next;
Node(String t,String a,int i,boolean v){
title=t;author=a;id=i;avail=v;
}
}
public class Library{
static Node head;
static void add(String t,String a,int i,boolean v){
Node n=new Node(t,a,i,v);
if(head!=null){head.prev=n;n.next=head;}
head=n;
}
static void count(){
int c=0;
Node t=head;
while(t!=null){c++;t=t.next;}
System.out.println(c);
}
public static void main(String[] args){
add("B1","A1",1,true);
add("B2","A2",2,false);
count();
}
}