package TheoryClass.OOPS.Inheritance.Example2;

/*
Created 28/07/2025
*/

public class GrandChild extends Child{
    GrandChild(int age,String name,long phoneNumber,String car)
    {
        super(age,name,phoneNumber,car);
    }

    public static void main(String[] args) {
        GrandChild gc=new GrandChild(20,"sampa",126667L,"bmw");
        gc.display();
        System.out.println(gc.car);
    }
}
