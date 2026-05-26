class A{
    public int area(int l , int b)
    {
        return l*b;
    }
}
class B{
    A a;

    int square(int n)
    {
        a = new A();
        return a.area(n, n);
    }
}
public class Main {
    public static void main(String arg[])
    {
        B b = new B();
        System.out.println(b.square(9));
    }
}

//output = 81