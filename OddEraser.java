import java.util.*;
public class OddEraser
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);

        int t=sc.nextInt();

        while(t-->0)
        {
            int n=sc.nextInt();
            int arr[]=new int[n];
            for(int i=0;i<n;i++)
            {
                arr[i]=sc.nextInt();
            }

             System.out.println(gcd(arr[0],arr[n-1]));

        }

            sc.close();
    }

    public static int gcd(int a,int b)
    {
        return b==0?a:gcd(b,a%b);
    }
}