public class IntegerSquareRoot { 
   public static void main(String[] args) { 
       int n = 50; 
       int root = 1; 
 
       for(int i = 1; i * i <= n; i++) { 
           root = i; 
       } 
 
       System.out.println("Sqrt (floor): " + root); 
   } 
} /* 
▶ Output 
Sqrt (floor): 7
public class IntegerSquareRoot { 
   public static void main(String[] args) { 
       int n = 50; 
       int root = 1; 
 
Soumik Karmakar - Object Oriented Programming with Java 
       for(int i = 1; i * i <= n; i++) { 
           root = i; 
       } 
 
       System.out.println("Sqrt (floor): " + root); 
   } 
} 
▶ Output 
Sqrt (floor): 7public class IntegerSquareRoot { 
   public static void main(String[] args) { 
       int n = 50; 
       int root = 1; 
 
Soumik Karmakar - Object Oriented Programming with Java 
       for(int i = 1; i * i <= n; i++) { 
           root = i; 
       } 
 
       System.out.println("Sqrt (floor): " + root); 
   } 
} 
▶ Output 
Sqrt (floor): 7*/