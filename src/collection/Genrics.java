package collection;

public class Genrics {

    static class A<T>
    {
       T a;

       public void setData(T a)
       {
           this.a = a;
       }

       public T getData()
       {
           return  a;
       }
    }

    public static void main(String[] arg)
    {
        A<String> obj = new A<>();
        obj.setData("heyy");
        System.out.println(obj.getData());
    }

    //b default paramater for genric is Object class
    //if ou dont tell type parameter it will work
}
