class Superclass
{
  public void disp1()
  {
  System.out.println("Iam Super class");
  }
}
class Subclass extends Superclass //Single inheritance..
{
  public void disp2()
  {
  System.out.println("Iam Sub class");
  }
}
class Single
{
public static void main(String S[])
{
  Subclass obj=new Subclass();
  obj.disp2();
  obj.disp1();
 
}
}
  