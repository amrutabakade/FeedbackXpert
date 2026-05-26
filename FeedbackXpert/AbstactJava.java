abstract class A{
    abstract void printing();
    void prints()
    {
        System.out.println("Non-abstarct");
    }
}

class B extends A{
    void printing()
    {
        System.out.println("abstarct-method");
    }
}

public class AbstactJava {
    public static void main(String args[]) throws Exception {
        B b = new B();
        b.printing();
        b.prints(); // Optionally call the non-abstract method to demonstrate its functionality
    }
}
