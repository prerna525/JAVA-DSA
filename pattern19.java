public class pattern19 {
    public static void main(String[]args)
    {
        int n =5;
        int iniS= 0;
        for(int i=0; i<n; i++)
        {
            //stars
            for( int j =1; j<=n-i;j++)
            {
                System.out.print("*");
            }
            //space
            for(int j=0; j<iniS; j++)
            {
                System.out.print(" ");
            }
            //stars
            for(int j=1; j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println();
            iniS+= 2;
        }
        int ini=8;
        for(int i=1; i<=n;i++)
        {
            //stars
            for( int j=1;j<=ini; j++)
        {
            System.out.print("*");
        }
            //space
            for( int j=0; j<=i; j++)
            {
                System.out.print(" ");
            }
            //stars
            for(int j=1;j<=i; j++)
            {
                System.out.print("*");
            }
            ini-=2;
            System.out.println();
        
        }
    }
    
}
