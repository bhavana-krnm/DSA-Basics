
public class GreaterCount {
    public static void main(String[] args) {

        int[] a = {10, 20, 30, 40, 50};
        int num = 25;
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] > num) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}
