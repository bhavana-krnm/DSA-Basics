public class Largest {
    public static void main(String[] args) {
        int[] a={23,76,90,34,65};
        int max=a[0];
        for(int i=0;i<a.length;i++){
            if(a[i]>max){
                max=a[i];
            }
        }
        System.out.println("Max element = "+max);
    }
}
