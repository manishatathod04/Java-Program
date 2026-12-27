
 class Constructor_Demo 
 {
     public Constructor_Demo()
     {
          System.out.println("Inside Default condtructor");
     }
 
    public Constructor_Demo( int i, int j)
     {
         System.out.println("Inside parameters condtructor");
     }
 

      public static void main(String A[])
   {
     Constructor_Demo dobj1 =new Constructor_Demo();
      Constructor_Demodobj2 =new Constructor_Demo(11, 21);

   }
 }   
