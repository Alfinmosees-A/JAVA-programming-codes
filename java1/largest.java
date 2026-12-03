import java.util.*;

public class largest
{
  public static void main(String[]args)
  {
    int l=0,sl=0;
    Scanner sc=new Scanner(System.in);
  
  int n=sc.nextInt();
      int[] arr= new int[n];

       for (int i=0;i<n;i++)
      {
        arr[i]=sc.nextInt();
      }
     

    for(int i=0;i<n;i++)
    {
      if(arr[i]>l)
      {sl=l;l=arr[i];}
      if(arr[i]<l & arr[i]>sl)
      sl=arr[i];
    }
    System.out.println("s="+sl);
  }    
}