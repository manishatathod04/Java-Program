 class Demo extends Thread
 {
    public void run()
    {
        System.out.println (" Thread is running ....+ThreadcurrentThread().getName");
    }
 }
 
 
 class ThreadDemo7
{

   public static void main(String A[])throws Exception 
  {
    System.out.println("Inside main thread");
        Demo dobj1 =new Demo();
        Demo dobj2 =new Demo();

        dobj1.setName("First_thread");
         dobj1.setName("Second_thread");
        dobj1.start();
        dobj2.start();

          dobj1.join();
          dobj2.join();
         System.out.println("End of main Thread");   // issue
} 
}