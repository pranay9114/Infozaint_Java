package span;

public class Reverse {
    static void reverse(int[] ar)
    {
        int i=0,j=ar.length-1;

        while(i<j)
        {
            int temp=ar[i];
            ar[i]=ar[j];
            ar[j]=temp;
            i++;
            j--;
        }
    }
 public static void main(String[] args) {
    int[] ar={20,42,88,10,99,6};
        System.out.println(" ");
        for(int i=0;i<ar.length;i++)
        {
            System.out.print((ar[i] +" "));
        }
        reverse(ar);
        System.out.println(" ");
        for(int i=0;i<ar.length;i++)
        {
            System.out.print(ar[i]+" ");
        }

}}

