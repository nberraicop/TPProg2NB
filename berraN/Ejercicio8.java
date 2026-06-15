package resol.berraN;
import java.util.*;
public class Ejercicio8{
 static double n(double l){return(l/8)*100;}
 static double d(double l){return(l/(8*1.15))*100;}
 public static void run(){
  Scanner sc=new Scanner(System.in);
  double l=sc.nextDouble();
  System.out.println(n(l));
  System.out.println(d(l));
 }}