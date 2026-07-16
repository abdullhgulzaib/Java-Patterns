public class Solid_Rhombus {
    public static void main(String[] args){
        int n=5;
        //Loop for rows
        for(int i=1;i<=n;i++){
            //loop for spaces
            for(int s=1;s<=n-i;s++){
                System.out.print(" ");
            }
            //loop for stars
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
