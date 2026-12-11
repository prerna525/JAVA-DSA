public class recursion4 {
    static void print(int n)
    {
        if(n==0)
        {
            return;
        }
        //blank 1
        print(n-1);
        System.out.println(n);
        //blanl 2
    }
    public static void main(String[]args)
    {
        print(9);
    }
}
