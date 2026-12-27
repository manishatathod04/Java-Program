interface Demo 
{
    int no = 11;   ///public static final
    void fun();     //public abstract
}

class Hello implements Demo
{
     public  void fun()       // write public in classs compusary
      {}
}

class  InterfaceDemoXX
{
    public static void main(String A[])
    {

       System.out.println(Demo.no); 
       // no chi det ahe mhnje public ahe aani 
      //  direct access hot ahe mhnje to static ahe
     //  Demo.no++;      // cannot assign a value to static final variable no
      // Demo.no++ // mhae nhi thevl tr te error ganrate krel to mhnje final cha 
      //   but , // madhe thevl tr to nhi krt error genrate final cha 
      // ++ mhnje ki final hot 
      // Demo.no =Demo.no + 1;
       // i++; -> i +1;
    }
}