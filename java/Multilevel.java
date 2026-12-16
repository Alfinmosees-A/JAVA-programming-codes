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
class Subclass2 extends Subclass //Multilevel inheritance..
{
  public void disp3()
  {
   System.out.println("Iam Subclass 2");
  }
}
class Multilevel
{
public static void main(String S[])
{
  Subclass2 obj=new Subclass2();
  obj.disp3();
  obj.disp1();
  obj.disp2();
}
}
  