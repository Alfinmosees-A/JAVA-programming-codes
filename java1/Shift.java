import java.util.*;

public class Shift
{
  public static void main(String[]args)
  {
    
    Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int[] arr=new int [n];

       for (int i=0;i<n;i++)
      {
        arr[i]=sc.nextInt();
      }
      System.out.println("enter the r:");
      int r=sc.nextInt();

      for (int i=r;i<n;i++)
      System.out.println(arr[i]);
      for (int i=0;i<r;i++)
      System.out.println(arr[i]);
//left shift
      System.out.println("left shift:");
      for (int i=n-r;i<n;i++)
      System.out.println(arr[i]);
      for (int i=0;i<n-r;i++)
      System.out.println(arr[i]);
  }
}