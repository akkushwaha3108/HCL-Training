package lambdaexpressionPractice;

public class MyClass {

  public static void main(String[] args) {
//        Message msg = ()->{
//            System.out.println("hello");
//        };
//        msg.show();

//OneParameter one = greet -> {
//    System.out.println("hiii "+ greet);
//};
//
//one.greeting("sayonara");

//      MultipleParameterNoReturn multipleParameterNoReturn = (a,b)->
//      {
//          System.out.println("sum of two number is "+(a+b));
//      };
//      multipleParameterNoReturn.add(5,2);

      MultipleParameterReturn multipleParameterReturn = (a,b)->
      {
          return a*b;
      };
      int multiply = multipleParameterReturn.multiplication(10,10);

      System.out.println("multiplication is "+multiply);
    }
}
