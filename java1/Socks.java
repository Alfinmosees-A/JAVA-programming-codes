import java.util.*;

public class Socks
{
  public static void main(String[]args)
  {
    
    Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int[] arr=new int [n];
      int f=0;
       for (int i=0;i<n;i++)
      {
        arr[i]=sc.nextInt();
      }
     
       for (int i=0;i<n-1;i++)
      { int count=1;
        for (int j=i+1;j<n;j++)
        {
        if(arr[i]==arr[j] && arr[i]>=0)
        {
          count++;
          arr[j]=-1;
        }
        
      }
      f+=count/2;
  }
  System.out.println(f);
}
}
