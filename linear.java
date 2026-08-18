public class linear {
    public static int linear(int[] a,  int key){
        for (int i = 0; i < a.length; i++) {
            if (a[i] == key) {
                return i; // Return the index if the key is found
            }
        }
        return -1; // Return -1 if the key is not found
    }public static void main(String[] args){
        int[] a = {50, 10, 33, 40, 26};
        int key = 40;
        System.out.println(linear(a, key));
    }

}