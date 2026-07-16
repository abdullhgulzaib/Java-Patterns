public class Hollow_Equilateral_Triangle {
    public static void main(String[] args) {
        int n = 5;
        int m=1;
        for (int i = 1; i <= n; i++) {
            //Print the leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            //Print the stars
            for (int j = 1; j <= m; j++) {
                if(j==1 || j==m || i==n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            m=m+2;
            System.out.println();
        }
    }
}