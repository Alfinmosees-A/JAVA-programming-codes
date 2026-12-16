import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
class Readfile
{
public static void main(String args[])throws IOException
{
int i;
FileInputStream fin;
try
{
 fin=new FileInputStream("Clgstudents.xlsx");
}
catch(FileNotFoundException e)
{
 System.out.println("File Not Found");
 return;
}
do
{
 i=fin.read();
 if(i!=-1)
  System.out.println((char)i);
}
while(i!=-1);
fin.close();
}
}