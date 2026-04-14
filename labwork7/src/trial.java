class A
{
     void show()
     {

     }
    void display()
    {
        System.out.println("This is a non-abstract method in an abstract class.");
    }
}
class B extends A
{
    void show()
    {
        System.out.println("This is the implementation of the abstract method in class B.");
    }
}
public class trial 
{
    public static void main(String[] args) 
    {
        A obj = new B();
        obj.show();
        obj.display();

    }
}