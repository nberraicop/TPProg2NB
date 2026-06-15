package resol.berraN;
public class Ejercicio10{
 public static void run(){
  String[] n={"A","B","C","D","E","F","G","H","I","J"};
  double[] a={4,5,7,9,6,3,8,10,2,7};
  for(int i=0;i<n.length;i++){
   String r;
   if(a[i]<5)r="Suspenso";
   else if(a[i]<7)r="Bien";
   else if(a[i]<9)r="Notable";
   else r="Sobresaliente";
   System.out.println(n[i]+" "+a[i]+" "+r);
  }
 }}