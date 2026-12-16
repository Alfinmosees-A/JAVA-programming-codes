import java.util.*;
import java.util.Arrays;
public class Dimension
{
   public static void main(String[] args)
   {
      Scanner in=new Scanner(System.in);
      int n=in.nextInt();
      int[][] arr=new int[n][n];
      int i,j;
      for(i=0;i<n;i++)
      {
         for(j=0;j<n;j++)
         { 
            arr[i][j]=in.nextInt();
         }
      }
      for(i=0;i<n;i++)
      {
         for(j=0;j<n;j++)
         {
            System.out.println(arr[i][j]);
         }
      }
   }
}
   

