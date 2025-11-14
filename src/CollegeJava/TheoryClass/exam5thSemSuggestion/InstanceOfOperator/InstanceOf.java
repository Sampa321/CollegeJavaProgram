package TheoryClass.exam5thSemSuggestion.InstanceOfOperator;

public class InstanceOf {
    public static void main(String [] args)
    {
        Dog d = new Dog();
        System.out.println(d instanceof Dog); //true
        System.out.println(d instanceof Animal); //true

        Animal a = new Animal();
        System.out.println(a instanceof Animal); //true
        System.out.println(a instanceof Dog); //false
    }
}
