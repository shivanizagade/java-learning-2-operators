// arithmetic operator have two types : 1.binary,2.unary
//binary='+','-','*','/','%(modulo(remainder))' (two operand )
//unary= '++','--'(one operand)
public class arithmetic_operator {
   public static void main (String args[]){
    int a = 10;
    int b = 5;
    System.out.println("addition =" + a+b);
    System.out.println( a-b);
      System.out.println(a*b);
       System.out.println(a/b);
        System.out.println(a%b);

   }
    
}
   
//(unary operand='++','--')
//a=a+1 = a++ or ++a (increment)
/*
pre increment = ++a value change then use
postincrement=a++ value use then change
 */
//(a=a-1)=a-- or --a (decrement)
/*
predecrement = --a
posdecrement =a--

 */

/*public class arithmetic_operator {
   public static void main (String args[]){
    int a = 10;
    int b = a++;
    //int c = a++;
    System.out.println(a);
    System.out.println(b);
   // System.out.println(c);
}}
   /*  */