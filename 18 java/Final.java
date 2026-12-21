class A
{
   final int a[]={1,2,3,4,5};
  void display()
  {
   
  System.out.println("class a");}
}
class B extends A
{
  void display()
  { 
    for(int i=0;i<5;i++)
    {
      System.out.println(a[i]);
      }
    
  System.out.println("class b");}
}
class Final
{
  public static void main(String []args)
  {
    A obj=new B();
    obj.a[0]= 10;
    obj.display();
  }
}