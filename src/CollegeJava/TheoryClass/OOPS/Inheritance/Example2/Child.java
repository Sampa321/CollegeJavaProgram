package TheoryClass.OOPS.Inheritance.Example2;

/*
Created 28/07/2025
*/

public class Child extends Parent {
    int age;
    String car;
    public void callParentClass(){
        System.out.println(super.phoneNumber);
        super.display();
        System.out.println(this.age);
    }

    Child(int age,String name,long phoneNumber,String car)
    {
        super(age,name,phoneNumber);
        this.car=car;
    }



    public static void main(String[] args) {
        Child obj = new Child(20,"sampa",787855,"BmW");
        System.out.println(obj.age);
        System.out.println(obj.phoneNumber);
        obj.display();
        //System.out.println(this.age);   //error,this keyword not allowed in static content
        //super.display();   //error,super keyword not allowed in static content
    }
}
