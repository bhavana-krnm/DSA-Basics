public class EvenAndOdd {
    public static void main(String[] args) {
        int[] a={1,9,2,8,3,5,7};
        int even=0,odd=0;
        for(int i=0;i<a.length;i++){
            if(a[i]%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Even Count = "+even);
        System.out.println("Odd Count = "+odd);
    }
}
