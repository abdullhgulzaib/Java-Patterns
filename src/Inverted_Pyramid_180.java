public class Inverted_Pyramid_180 {
    public static void main(String arg[]){
        int n=5,m=5;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=m;j++)
            {
                if(i+j>m){ System.out.print("*");}

                else{System.out.print(" ");}
            }
//            m=m-1;
            System.out.println();
        }
    }
}
