public class LargestPower {
    public static void main(String[] args) {

        int n = 50;
        int power = 1;

        while (power * 2 <= n) {
            power = power * 2;
        }

        System.out.println(power);
    }
}