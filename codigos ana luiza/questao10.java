 import java.util.Scanner;
 public class questao10 {
    public static void main(String[] args) {
       
        Scanner input=new Scanner(System.in);

        System.out.println("digite sua idade em anos: ");
        int Idade= input.nextInt();
        int Meses= Idade*12;
        int Dias= Idade*365;
        
        System.out.println("idade: "+Idade+ "anos");
        System.out.print("equivale a" +Meses+ "meses ou"+Dias+"dias");
        input close();
    }
}
