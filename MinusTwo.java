import java.util.Scanner;

public class MinusTwo {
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

         System.out.println(maxFrequency(n,arr));
        }



        sc.close();
}



public static int maxFrequency(int n,int[] arr)
{
    int count[]=new int[3];

    for(int i=0;i<n;i++)
    {
        if(arr[i]%2!=0)
        {
               count[0]++;
        }
        else if(arr[i]%2==0)
        {
            if((arr[i]/2)%2!=0)
            {
                count[1]++;
            }
            else{
                count[2]++;
            }
        }
    }


    int max=count[0];

    for(int i=1;i<3;i++)
    {
        if(count[i]>max) max=count[i];
    }


    return max;

}

}
