package TheoryClass.OOPS.Inheritance.Example2;

/*
Created 28/07/2025
*/

public class Parent {
    int age;
    String name;
    long phoneNumber;
    Parent(int age,String name,long phoneNumber){
        this.age=age;
        this.name=name;
        this.phoneNumber=phoneNumber;
    }

    public void display(){
        System.out.println("Age:"+age);
        System.out.println("Name:"+name);
        System.out.println("PhoneNumber:"+phoneNumber);
    }
}
