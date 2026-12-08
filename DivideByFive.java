public class DivideByFive {
    public static void main(String[] args) {

        int num = 625;
        int count = 0;

        while (num > 0) {
            num = num / 5;
            count++;
        }

        System.out.println("Count = " + count);
    }
}