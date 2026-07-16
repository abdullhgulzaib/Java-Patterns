public class Equilateral_Triangle_with_Numbers {
    public static void main(){
        int n=4;
        //loop for rows
        for(int i=1;i<=n;i++){
               //loop for spaces
               for(int s=1;s<=n-i;s++){
                   System.out.print(" ");
               }
               //loop for stars
               for(int j=1;j<=i;j++){
                   for(int m=i;m>=j;m--){
                       System.out.print(m);

                   }
               }
               System.out.println();


        }
    }
}
