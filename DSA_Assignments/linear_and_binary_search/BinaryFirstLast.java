import java.util.*;
public class BinaryFirstLast{
static int first(int[] arr,int t){
int l=0,r=arr.length-1,res=-1;
while(l<=r){
int m=(l+r)/2;
if(arr[m]==t){res=m;r=m-1;}
else if(arr[m]<t) l=m+1;
else r=m-1;
}
return res;
}
static int last(int[] arr,int t){
int l=0,r=arr.length-1,res=-1;
while(l<=r){
int m=(l+r)/2;
if(arr[m]==t){res=m;l=m+1;}
else if(arr[m]<t) l=m+1;
else r=m-1;
}
return res;
}
public static void main(String[] args){
int[] arr={1,2,2,2,3};
int t=2;
System.out.println(first(arr,t)+" "+last(arr,t));
}
}