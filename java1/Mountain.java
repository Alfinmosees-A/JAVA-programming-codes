
import java.util.Scanner;


public class Mountain
{
  public static void main(String[]args)
  {
    int count=0;
    char x;
    Scanner sc= new Scanner(System.in);
    String a= sc.nextLine();
    for (int i = 0; i < a.length(); i++) 
    {
        x=a.charAt(i);
        if(x=='U'||x=='u')
        {
          count++;
        }
        else
        {
          count--;
        }

    }
    System.out.println(count);
  }
}