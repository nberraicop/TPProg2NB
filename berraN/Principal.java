package resol.berraN;
import java.util.Scanner;
public class Principal {
 public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  int op=sc.nextInt();
  switch(op){
   case 1:Ejercicio1.run();break;
   case 2:Ejercicio2.run();break;
   case 3:Ejercicio3.run();break;
   case 4:Ejercicio4.run();break;
   case 5:Ejercicio5.run();break;
   case 6:Ejercicio6.run();break;
   case 7:Ejercicio7.run();break;
   case 8:Ejercicio8.run();break;
   case 9:Ejercicio9.run();break;
   case 10:Ejercicio10.run();break;
  }
 }
}