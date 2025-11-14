package TheoryClass.exam5thSemSuggestion.HierchicalInheritance;

class Animal{
    public void Animal_method(){
        System.out.println("Animal method...");
    }
}
class cat extends Animal{
    public void cat_method(){
        System.out.println("cat method...");
    }
}
class Dog extends Animal{
    public void dog_Method(){
        System.out.println("Dog method...");
    }
}
public class TestInheritance {
    public static void main(String[] args) {
      cat c = new cat();
      c.cat_method();
      c.Animal_method();
    }
}
