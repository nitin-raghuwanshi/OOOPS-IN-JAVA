
public class CountDigits { 
   public static void main(String[] args) { 
       int n = 5829; 
       int count = 0; 
 
       for(; n != 0; n /= 10) { 
           count++; 
       } 

 
       System.out.println("Digits: " + count); 
   } 
} /* 
▶ Output 
Digits: 4 
✅
 Java Code 
public class CountDigits { 
   public static void main(String[] args) { 
       int n = 5829; 
       int count = 0; 
 
       for(; n != 0; n /= 10) { 
           count++; 
       } 
Soumik Karmakar - Object Oriented Programming with Java 
 
       System.out.println("Digits: " + count); 
   } 
} 
▶ Output 
Digits: 4 ✅
 Java Code 
public class CountDigits { 
   public static void main(String[] args) { 
       int n = 5829; 
       int count = 0; 
 
       for(; n != 0; n /= 10) { 
           count++; 
       } 
Soumik Karmakar - Object Oriented Programming with Java 
 
       System.out.println("Digits: " + count); 
   } 
} 
▶ Output 
Digits: 4 */
