import java.util.*;
public class NQueens{
static boolean solve(int n,int row,int[] col,boolean[] d1,boolean[] d2){
if(row==n) return true;
for(int c=0;c<n;c++){
int id1=row-c+n;
int id2=row+c;
if(!col[c]&&!d1[id1]&&!d2[id2]){
col[c]=d1[id1]=d2[id2]=true;
if(solve(n,row+1,col,d1,d2)) return true;
col[c]=d1[id1]=d2[id2]=false;
}
}
return false;
}
public static void main(String[] args){
int n=4;
boolean[] col=new boolean[n];
boolean[] d1=new boolean[2*n];
boolean[] d2=new boolean[2*n];
System.out.println(solve(n,0,col,d1,d2));
}
}