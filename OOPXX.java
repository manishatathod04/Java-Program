 
 class Arthimatic 
 {
    public int No1;
    public int No2;

        public Arthimatic()   ///default
        {
           this.No1= 0; 
           this.No2 = 0;
        }

         public Arthimatic(int i, int j)   ///parameters
      {
         this.No1 =i;
         this.No2 =j;
      }

       int Addition()
      {
        int Ans =0;
        Ans =this.No1 + this.No2;
        return Ans;
      }
 
      int Subtraction()
      {
        int Ans =0;
        Ans =this.No1 - this.No2;
        return Ans;
      }
}
class OOPXX
 {
    public static void main(String A[])
    {
        Arthimatic aobj =new Arthimatic (11,21);
         
         int Result =0;
        Result = aobj.Addition();
        System.out .println("Addition is :" +Result);

        Result =aobj.Subtraction();
        System.out.println("Subtraction is :" +Result);



    }
 }