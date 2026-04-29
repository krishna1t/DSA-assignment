import java.util.*;
public class BinaryPeak{
public static void main(String[] args){
int[] arr={1,3,5,4,2};
int l=0,r=arr.length-1;
while(l<=r){
int m=(l+r)/2;
boolean left=m==0||arr[m]>arr[m-1];
boolean right=m==arr.length-1||arr[m]>arr[m+1];
if(left&&right){System.out.println(arr[m]);break;}
else if(m>0&&arr[m-1]>arr[m]) r=m-1;
else l=m+1;
}
}
}