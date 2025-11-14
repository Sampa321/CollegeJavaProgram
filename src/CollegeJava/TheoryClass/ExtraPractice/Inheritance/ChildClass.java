package TheoryClass.ExtraPractice.Inheritance;

public class ChildClass extends ParentClass{
    ChildClass(){
        super();
        System.out.println("This is child class");
    }
    public static void main(String[] args) {
        ChildClass obj=new ChildClass();
    }
}
