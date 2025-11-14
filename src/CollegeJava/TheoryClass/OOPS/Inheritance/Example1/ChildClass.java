package TheoryClass.OOPS.Inheritance.Example1;
/*
24/07/2025
 */
public class ChildClass extends Encapsulation {
    public ChildClass(String name,int age,int rollNumber,long phoneNumber){
        super(name,age,rollNumber);
        this.phoneNumber=phoneNumber;

    }
    public void display(){
        System.out.println(super.getName()+" "+super.getAge()+" "+super.getRollNo()+" "+this.phoneNumber);
    }

    public static void main(String[] args) {
        ChildClass child=new ChildClass("Sampa",20,313,8986767);
        child.display();
    }
}
