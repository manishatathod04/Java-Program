import java.util.*;

class ExceptionDemo2X
{
public static void main(String A[])
{ 
     Scanner sobj = new Scanner(System.in);
int Arr[]= { 11,21,52,101,111};
int index =0;

try
{
    System.out.println( "Enter the index :");
    index =sobj.nextInt();
        
        // Exception prone code
    System.out.println("Element is : "+Arr[index]);
    }
    catch(ArrayIndexOutOfBoundsException aobj)
    {
        System.out.println(" Inside of catch");
    }
 System.out.println("End of main");
}
}
    

