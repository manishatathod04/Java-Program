interface A
{
   void fun();
}

interface B
{
    void fun( int no);

}

class Demo implements A,B
{
     public  void fun()       // write public in classs compusary
      {
        System.out.println("Inside fun");
      }
       public  void fun(int no )       // write public in classs compusary
      {
        System.out.println("Inside with no ");
      }
}

class  InterfaceDemoXXXXX
{
    public static void main(String A[])
    {

       Demo dobj = new Demo();

       dobj.fun();
       dobj.fun(11 );

    }
}