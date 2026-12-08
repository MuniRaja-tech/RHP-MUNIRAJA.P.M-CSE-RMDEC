import java.util.*;

public class BFSRABBITCARROT {


    public static int bfs(char[][] grid,int i,int j,int row,int col)
    {

        Queue<int[]> queue=new LinkedList<>();

        boolean visited[][]=new boolean[row][col];

        int dr[][]={{-1,0},{0,1},{1,0},{0,-1},{-1,-1},{-1,1},{1,1},{1,-1}};

        int steps=0;

        queue.add(new int[]{i,j});
        visited[i][j]=true;

        while(!queue.isEmpty())
        {
            int size=queue.size();

            for(int k=0;k<size;k++)
            {
                int[] curr=queue.poll();
                
                int r=curr[0];
                int c=curr[1];

                if(grid[r][c]=='C')
                {
                    return steps;
                }

                for(int st=0;st<8;st++)
                {
                    int nr=r+dr[st][0];
                    int nc=c+dr[st][1];

                    if(nr<0||nr>=row||nc<0||nc>=col||visited[nr][nc]||grid[nr][nc]=='1')
                    {
                        continue;
                    }


                    if((grid[nr][nc]=='0'||grid[nr][nc]=='C')&&!visited[nr][nc])
                    {
                        queue.add(new int[]{nr,nc});
                        visited[nr][nc]=true;
                    }

                }



            }

            steps++;

        }

        return -1;
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        int row=sc.nextInt();
        int col=sc.nextInt();

        sc.nextLine();

        char[][] grid=new char[row][col];

        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                grid[i][j]=sc.next().charAt(0);
            }
        }



        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                if(grid[i][j]=='R')
                {
                    //BFS
                    int ans=bfs(grid,i,j,row,col);
                    System.out.print(ans);
                    return;

                }
            }
        }

        System.out.print(-1);


        sc.close();

        
    }
    
}
