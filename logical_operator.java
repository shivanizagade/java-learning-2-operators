/*
logical operator =
&& = logical and (both true then true otherwise false)
|| = logical or   (both false then false otherwise true  )
!  = logical not   (true--> false , false--> true )
 */

public class logical_operator {
  public static void main (String args[]){
    System.out.println((3>2)&&(5>2));
    System.out.println((3>6)||(5>9));
    System.out.println(3>9);
  }  
}
