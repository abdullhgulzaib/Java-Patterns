public class Palindrom {
    public static void main(){
        int n=5;
        //loop for rows
        for(int i=1;i<=n;i++){
            //loop for spaces
            for(int s=1;s<=n-i;s++){
                System.out.print(" ");
            }
            //loop for first half
            for(int m=i;m>=1;m--){
                System.out.print(m);

            }
            //loop for second half
            for(int p=2;p<=i;p++){
                System.out.print(p);
            }
            System.out.println();
        }
    }
}
