package TheoryClass.exam5thSemSuggestion.DefaultAndParameterizedConstructor;

public class ParameterizedConstructor {
    int id;
    String name;
    int age;
    ParameterizedConstructor(int i,String n,int a)
    {
        id= i ;
        name = n;
        age = a;
    }
    void show(){
        System.out.println(id+" "+name+" "+age);
    }
    public static void main(String[] args) {
        ParameterizedConstructor obj= new ParameterizedConstructor(123,"sampa",56);
        obj.show();
    }
}
