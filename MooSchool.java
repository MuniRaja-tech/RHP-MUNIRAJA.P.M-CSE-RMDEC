import java.util.Scanner;

public class MooSchool
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int t=sc.nextInt();
        while(t-->0)
        {

        int n=sc.nextInt();
        int k=sc.nextInt();
        sc.nextLine(); 

        String s=sc.nextLine();

        System.out.println(minCount(n,k,s));
        }



        sc.close();
    }

    public static int minCount(int n,int k,String s)
    {
           int F=n/k;

           int count=0;

           boolean[] flag=new boolean[F];
           int index=0;

           for(int i=0;i<s.length();i++)
           {
               if(s.charAt(i)=='0')
               {
                    index=i/k;
                    flag[index] = true;
                   
               }

                
                    
                

           }
            
           for(boolean f:flag)
           {
            if(f==false) count++;
           }
           return count;
    }
}
