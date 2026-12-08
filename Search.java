public class Search {
    public static void main(String[] args) {
        int[] s={1,2,3,4,5};
        int key=4;
        int found=0;
        for(int i=0;i<s.length;i++){
            if(s[i]==key){
                System.out.println("Element Found !");
                found=1;
            }
        }
        if(found==0){
            System.out.println("Element not found !");
        }
    }
}
