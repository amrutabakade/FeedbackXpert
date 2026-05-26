class A{
    int a = 9;
}
class B{
    int b = 20;
}

// class C extends A, B{
//     // this is not supported single class cannot extend more than one class
// }

interface AI{
    int a = 9;
    void printa();
}
interface BI{
    // int a;
    int b = 10;
    void printb();
}
class CI implements AI, BI{
    
    public void printa()
    {
        System.out.println(a);
    }
    public void printb()
    {
        System.out.println(b);
    }
}
public class Multiple {
    public static void main(String arg[])
    {
        CI c = new CI();
        c.printa();
        c.printb();
    }
}
