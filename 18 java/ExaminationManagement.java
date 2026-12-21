class Examination
{
    double calculateResult()
    {
        return 0;
    }
}
class TheoryExamination extends Examination
{
    double written=80, internal=90;

    double calculateResult()
    {
        return written*0.8+internal*0.2;
    }
}
class PracticalExamination extends Examination
{
    double practical=85, viva=75;

    double calculateResult()
    {
        return practical*0.6+viva*0.4;
    }
}
class ProjectExamination extends Examination
{
    double project=90, presentation=80;

    double calculateResult()
    {
        return project*0.7+presentation*0.3;
    }
}
class StaticExam
{
    static void calculateResult()
    {
        System.out.println("Base static method");
    }
}
class StaticTheory extends StaticExam
{
    static void calculateResult()
    {
        System.out.println("Derived static method");
    }
}

class ExaminationManagement
{
    static void display(Examination obj)
    {
        System.out.println("Examination overload");
    }

    static void display(TheoryExamination obj)
    {
        System.out.println("Theory overload");
    }

    public static void main(String[]args)
    {
        Examination obj[]={new TheoryExamination(),new PracticalExamination(),new ProjectExamination()};
        for (int i=0 ; i<obj.length ; i++)
        {
            System.out.println(obj[i].calculateResult());
        }

        Examination e= new TheoryExamination();
        System.out.println(e.calculateResult());

       
        display(e);
        display(new TheoryExamination());

        StaticExam s= new StaticTheory();
        s.calculateResult();
        StaticTheory.calculateResult();
    }
}