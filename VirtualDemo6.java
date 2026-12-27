class Base
{
    
      int  i, j;
    void fun()
     {System.out.println(" Base fun \n"); }  //1000
     void gun()
    {System.out.println(" Base gun \n"); }  //2000
        void sun()
    { System.out.println(" Base  sun\n") ;}  //3000
     void run()
    {System.out.println(" Base  run\n" ) ; }//4000
}

  class Derived extends Base 
  {
    
        int x;
    void fun()
    {
        System.out.println(" Derived fun \n"); ///5000
    }
     void sun()                   //6000
    { System.out.println(" Derived  sun\n"); }
     void mun()
    {System.out.println(" Derived  mun\n"); } //7000
     void bun()     //error
    { System.out.println(" Derived  bun\n"); }//8000
    
  }
  class VirtualDemo6
  {
    public static void main(String A[])

{
     
     Base  bp =new Derived();
     


    bp.fun();
    bp.gun();
    bp.sun();
    bp.run();
    // bp.bun();   // error
    // bp.mun();// error
}

    

    
  }
