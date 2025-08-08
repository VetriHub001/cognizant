class name{
    public static void main(String a[]){
        short age=-128;
        String name= "vetri";

        System.out.println(name);
        System.out.println(age);
      }
}

class datatypes{
  public static void main(String a[]){
    byte  num1 = 127;    //1byte   -128 to 127
    short num2 = 32767;   //2byte  -32768 to 32767
    int age = 20;         //4byte  -32768 to 32767-2147483648 to 2147483647
    char lastname = 'c'; // 2Byte
    long num3 =  9223372036854775807l;  // 4byte    -9223372036854775808 to 9223372036854775807
    float height = 175.5f;  // 1.40239846e-45f to 3.40282347e+38f
    double dheight = 175.5; // 4.94065645841246544e-324 to 1.79769313486231570e+308

    boolean var = true;

    System.out.println(num1);
    System.out.println(num2);
    System.out.println(age);
    System.out.println(lastname);
    System.out.println(num3);
    System.out.println(height);
    System.out.println(dheight);
    System.out.println(var);
  }
}