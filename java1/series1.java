import java.util.*;
class series1
{
  public static void main (String[]args)
  {
    series1 s= new series1();
  }
  series1()
  {
    int t=1;
    Scanner sc= new Scanner (System.in);
    System.out.println("enter x :");
      int x= sc.nextInt();
    System.out.println("enter n :");
    int n=sc.nextInt();
    for(int i=1;i<=n;i++)
    {
      t*=x;
      System.out.println(t);

    }

  }
}