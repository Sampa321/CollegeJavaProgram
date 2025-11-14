package TheoryClass.exam5thSemSuggestion.DefaultAndParameterizedConstructor;

public class DefaultConstructor {
    int id;
    String name;
    void show(){
        System.out.println(id+" "+name);
    }
    public static void main(String[] args) {
        DefaultConstructor obj = new DefaultConstructor();
        obj.show();
    }
}
