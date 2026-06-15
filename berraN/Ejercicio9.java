package resol.berraN;
import java.util.*;
public class Ejercicio9{
 public static void run(){
  int[] b={20000,10000,1000,500,200,100,50,20,10};
  Scanner sc=new Scanner(System.in);
  int m=sc.nextInt();
  for(int x:b){
   int c=m/x;
   if(c>0){System.out.println(x+":"+c);m%=x;}
  }
 }}