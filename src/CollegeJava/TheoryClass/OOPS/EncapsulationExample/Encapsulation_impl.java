package TheoryClass.OOPS.EncapsulationExample;

import static java.lang.System.out;
public class Encapsulation_impl {
    public static void main(String[] args) {
        Encapsulation obj; //Encapsulation datatype
        obj = new Encapsulation("Sampa Nayak",19,313);
        //use getter method
        out.println(obj.getName());
        out.println(obj.getAge());
        out.println(obj.getRollNo());

        //use setter method
        obj.setName("Sampa");
        out.println(obj.getName());
    }
}
