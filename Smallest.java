
public class Smallest {
    public static void main(String[] args) {

        int[] a = {23, 76, 90, 34, 65};
        int min = a[0];

        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
            }
        }

        System.out.println("Smallest element = " + min);
    }
}
