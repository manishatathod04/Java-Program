interface A
{
   void fun();
}

interface B
{
    void gun();

}

class Demo implements A,B
{
     public  void fun()       // write public in classs compusary
      {
        System.out.println("Inside fun");
      }
       public  void gun()       // write public in classs compusary
      {
        System.out.println("Inside gun");
      }
}

class  InterfaceDemoXXXX
{
    public static void main(String A[])
    {

       Demo dobj = new Demo();

       dobj.fun();
       dobj.gun();

    }
}