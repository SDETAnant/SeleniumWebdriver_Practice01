package java8_FunctionalInterfaces;



class StringProg{
   public static void main(String args[])
    {
         int num[]={10,1,2,4,6,9};
         System.out.print("{");
         for (int i = num.length - 1; i >= 0; i--) {
             System.out.print(num[i]);
             if (i != 0) {
                 System.out.print(", ");
             }
         }
         System.out.print("}");
    }


}