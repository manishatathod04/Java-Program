import java.util.*;

class ExceptionDemo2
{
public static void main(String A[])
{ 
     Scanner sobj = new Scanner(System.in);
int Arr[]= { 11,21,52,101,111};
int index =0;
System.out.println( "Enter the index :");
 index =sobj.nextInt();
    
     // Exception prone code
 System.out.println("Element is : "+Arr[index]);

 System.out.println("End of main");
}
} //Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: 
 // Index 5 out of bounds for length 5 

