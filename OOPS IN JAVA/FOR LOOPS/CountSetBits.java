public class CountSetBits { 
   public static void main(String[] args) { 
       int n = 23; 
       int count = 0; 
 
       for(; n > 0; n >>= 1) { 
           if((n & 1) == 1) { 
               count++; 
           } 

       } 
 
       System.out.println("Set bits: " + count); 
   } 
} /* 
▶ Output 
Set bits: 4
public class CountSetBits { 
   public static void main(String[] args) { 
       int n = 23; 
       int count = 0; 
 
       for(; n > 0; n >>= 1) { 
           if((n & 1) == 1) { 
               count++; 
           } 
Soumik Karmakar - Object Oriented Programming with Java 
       } 
 
       System.out.println("Set bits: " + count); 
   } 
} 
▶ Output 
Set bits: 4public class CountSetBits { 
   public static void main(String[] args) { 
       int n = 23; 
       int count = 0; 
 
       for(; n > 0; n >>= 1) { 
           if((n & 1) == 1) { 
               count++; 
           } 
Soumik Karmakar - Object Oriented Programming with Java 
       } 
 
       System.out.println("Set bits: " + count); 
   } 
} 
▶ Output 
Set bits: 4*/