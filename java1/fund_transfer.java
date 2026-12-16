import java.util.*;

public class fund_transfer
{
  public static void main(String[]args)
  {
    
    Scanner sc=new Scanner(System.in);
    System.out.println("enter choice:\n1.NEFT\n2.UPI\n3.IMPS\n4.MOB WALLET");
    int x=sc.nextInt();
    sc.nextLine();
     fund_transfer obj=new fund_transfer();
  switch (x)
  {
  case 1: {
    long acc_no=sc.nextLong ();
    double amount=sc.nextDouble();
    obj.transfer(acc_no,amount);
   break;
  }
  case 2:{ 
    String acc_no=sc.nextLine();
    double amount=sc.nextDouble();
     obj.transfer(acc_no,amount);
  break;
  }
  case 3:{
    long acc_no=sc.nextLong ();
    double amount=sc.nextDouble();
    boolean is_imidiate=sc.nextBoolean();
     obj.transfer(acc_no,amount,is_imidiate);
     break;
  }
  case 4:
    String mobile_no=sc.nextLine ();
    int amount=sc.nextInt();
     obj.transfer(mobile_no,amount);
    break;

  default:
    System.out.println("invalid input");
  }
  }
   public void transfer (long acc_no, double amount)
  {
    System.out.println("FUND TRANSFERED VIA NEFT WITH 0 TRANSACTION FEE");
  }
  
  public void transfer (String acc_no, double amount)
  {
    if(amount>100000)
    System.out.println("FUND TRANSFERED VIA NEFT WITH 0 TRANSACTION FEE");
    else
     System.out.println("FUND TRANSFERED VIA UPI");
  }

  public void transfer (long acc_no, double amount,boolean is_imidiate)
  {
    if(is_imidiate==true)
    System.out.println("FUND TRANSFERED VIA IMPS");
    else
    {
     transfer(acc_no, amount);
    }
  }

   public void transfer (String mobile_no, int amount)
  {
    System.out.println("FUND TRANSFERED VIA mobile wallet");
  }
  

   

}