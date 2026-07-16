public class Buterfly_Pattern {
    public static void main(String[] args) {
        int n = 4, m = 8;
        //Loop for starting 4 Rows
        for (int i = 1; i <= n; i++) {
            //loop for starting stars
            for (int s = 1; s <= i; s++) {
                System.out.print("*");
            }
            // loop for spaces
            for (int k = 1; k <= m - (2 * i); k++) {
                System.out.print(" ");
            }
            //loop for Ending stars
            for (int s = 1; s <= i; s++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //Loop for last 4 rows
        for (int i = n; i >= 1; i--) {
            //loop for starting stars
            for (int s = 1; s <= i; s++) {
                System.out.print("*");
            }
            // loop for spaces
            for (int k = 1; k <= m - (2 * i); k++) {
                System.out.print(" ");
            }
            //loop for Ending stars
            for (int s = 1; s <= i; s++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
