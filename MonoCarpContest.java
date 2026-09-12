import java.util.Scanner;

public class MonoCarpContest
{
    public static void main(String[] args) {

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
           
         System.out.println(minSwap(n,arr));
         
        }

        sc.close();
        
    }

    public static int minSwap(int n,int[] arr)
    {
        int zerocount=0;
        for(int num:arr)
        {
            if(num==0) zerocount++;
        }

        if(zerocount<2) return -1;

        int ans=0;

        if(arr[0]==1) ans++;
        if(arr[n-1]==1) ans++;

        return ans;
    }
}