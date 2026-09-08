import  java.util.*;
public class C101 {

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

        maxScore(n,arr);

         
        }



        sc.close();
}

public static  void maxScore(int n,int[] arr)
{
   int left=0;
   int right=n-1;

   while(left<n&&arr[left]==0) left++;
   while(right>=0&&arr[right]==0) right--;

   if(left<=right)
   {
    for(int i=left+1;i<right;i++)
    {
        if(arr[i]==-1) arr[i]=0;
    }

    
   arr[left]=arr[right]=1;

   }


   for(int i=0;i<n;i++)
   {
    System.out.print(arr[i]+" ");

   }
   System.out.println();

    



}
    
}
