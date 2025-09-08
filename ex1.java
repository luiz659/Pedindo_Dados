import java.util.Scanner;
 
   public class ex1{
      public static void main(String[] args){
        Scanner cvc = new Scanner(System.in);
   
        System.out.println("Qual é o seu nome?");
        String nome = cvc.nextLine();
  
        System.out.println("Qual é a sua idade?");
        int idade = cvc.nextInt();
        cvc.nextLine();
       
        
        System.out.println("Qual é o seu CPF?");
        String cpf = cvc.nextLine();
        cvc.close();
       
        
      
   }
}

     
         