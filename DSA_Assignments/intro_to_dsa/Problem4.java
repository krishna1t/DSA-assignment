import java.util.*;
public class Problem4 {
    static void bubble(int[] a){
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length-i-1;j++){
                if(a[j]>a[j+1]){
                    int t=a[j];a[j]=a[j+1];a[j+1]=t;
                }
            }
        }
    }
    static void insertion(int[] a){
        for(int i=1;i<a.length;i++){
            int key=a[i],j=i-1;
            while(j>=0&&a[j]>key){a[j+1]=a[j];j--;}
            a[j+1]=key;
        }
    }
    static void merge(int[] a,int l,int r){
        if(l>=r) return;
        int m=(l+r)/2;
        merge(a,l,m);
        merge(a,m+1,r);
        int[] t=new int[r-l+1];
        int i=l,j=m+1,k=0;
        while(i<=m&&j<=r){
            if(a[i]<=a[j]) t[k++]=a[i++];
            else t[k++]=a[j++];
        }
        while(i<=m) t[k++]=a[i++];
        while(j<=r) t[k++]=a[j++];
        for(int x=0;x<t.length;x++) a[l+x]=t[x];
    }
    static void quick(int[] a,int l,int r){
        if(l>=r) return;
        int p=a[r],i=l-1;
        for(int j=l;j<r;j++){
            if(a[j]<=p){
                i++;
                int t=a[i];a[i]=a[j];a[j]=t;
            }
        }
        int t=a[i+1];a[i+1]=a[r];a[r]=t;
        int pi=i+1;
        quick(a,l,pi-1);
        quick(a,pi+1,r);
    }
    public static void main(String[] args){
        int[] a={5,3,8,1,2};
        int[] b=a.clone();
        int[] c=a.clone();
        int[] d=a.clone();
        bubble(a);
        insertion(b);
        merge(c,0,c.length-1);
        quick(d,0,d.length-1);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.toString(c));
        System.out.println(Arrays.toString(d));
    }
}