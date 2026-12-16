import java.util.*;
class series2
{
  public static void main (String[]args)
  {
    series2 s= new series2();
  }
  series2()
  {
    double t=1;
    double f=1;
    Scanner sc= new Scanner (System.in);
    System.out.println("enter x :");
      int x= sc.nextInt();
    System.out.println("enter n :");
    int n=sc.nextInt();
    for(int i=1;i<=n;i++)
    {
      t*=x;
      f=f+(1/t);
    }
    System.out.println(f);

  }
}