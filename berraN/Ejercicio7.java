package resol.berraN;
import java.util.*;
public class Ejercicio7{
 public static void run(){
  Scanner sc=new Scanner(System.in);
  int n=sc.nextInt();
  for(int i=1;i<=n;i++){
   for(int j=0;j<i;j++)System.out.print("*");
   System.out.println();
  }
 }}