class Superclass
{
  public void disp1()
  {
  System.out.println("Iam Super class");
  }
}
class Subclass extends Superclass
{
  public void disp2()
  {
  System.out.println("Iam Sub class");
  }
}
class Subclass2 extends Subclass //Try
{
  public void disp3()
  {
   System.out.println("Iam Subclass 2");
  }
}
class Subclass3 extends Subclass2
{
 public void disp4()
 {
  System.out.println("Iam a try class");
 }
}
class Try
{
public static void main(String S[])
{
  Subclass3 obj=new Subclass3();
  obj.disp1();
  obj.disp2();
  obj.disp3();
  obj.disp4();
}
}
  