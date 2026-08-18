public class inverse {

    static int[] inverseArray(int[] a)
    {
        int[] b = new int[a.length];

        for(int i=0;i<a.length;i++)
        {
            int val=a[i];
            b[val]=i;
        }
        return  b;
    }

    public static void main(String[] args) {
        int[] a={2,3,1,0,4};

        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }
        System.out.println();

        int[] b=inverseArray(a);
        for(int i=0;i<b.length;i++)
        {
            System.out.print(b[i]+" ");
        }

    }
    
}