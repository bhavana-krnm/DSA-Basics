public class AverageArray {
    public static void main(String[] args) {
        int[] a={34,87,98,56,39};
        double sum=0;
        for(int i=0;i<a.length;i++){
            sum=sum+a[i];
        }
        double avg=sum/a.length;
        System.out.println("Average = "+avg);
    }
}
