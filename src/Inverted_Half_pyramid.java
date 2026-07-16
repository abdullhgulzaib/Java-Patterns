public class Inverted_Half_pyramid {
    public static void  main(String arg[]){
        int n=5,m=5;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                System.out.print("*");
            }
            m=m-1;
//            n=n-1;
            System.out.println();
        }
    }
}
