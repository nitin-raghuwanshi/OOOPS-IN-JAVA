public class ArmstrongNumber { 
   public static void main(String[] args) { 
       int n = 153; 
       int temp = n; 
       int sum = 0; 
 
       for(; temp != 0; temp /= 10) { 
           int d = temp % 10; 
           sum += d * d * d; 
       } 
 
       if(sum == n) 
           System.out.println("Armstrong"); 
           System.out.println("Not Armstrong"); 
   } 
} /* 
▶ Output 
Armstrong
public class ArmstrongNumber { 
   public static void main(String[] args) { 
       int n = 153; 
       int temp = n; 
       int sum = 0; 
 
       for(; temp != 0; temp /= 10) { 
           int d = temp % 10; 
           sum += d * d * d; 
       } 
 
       if(sum == n) 
           System.out.println("Armstrong"); 
Soumik Karmakar - Object Oriented Programming with Java 
       else 
           System.out.println("Not Armstrong"); 
   } 
} 
▶ Output 
Armstrongpublic class ArmstrongNumber { 
   public static void main(String[] args) { 
       int n = 153; 
       int temp = n; 
       int sum = 0; 
 
       for(; temp != 0; temp /= 10) { 
           int d = temp % 10; 
           sum += d * d * d; 
       } 
 
       if(sum == n) 
           System.out.println("Armstrong"); 
Soumik Karmakar - Object Oriented Programming with Java 
       else 
           System.out.println("Not Armstrong"); 
   } 
} 
▶ Output 
Armstrong*/