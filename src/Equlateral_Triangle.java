public class Equlateral_Triangle {
    public static void main(String[] args) {
        int n = 4;
        int m=1;
        for (int i = 1; i <= n; i++) {
            //Print the leading spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            //Print the stars
            for (int j = 1; j <= m; j++) {
                System.out.print("*");
            }
            m=m+2;

            // 3. Move to the next line
            System.out.println();
        }
    }
}