package resol.berraN;
import java.time.*;import java.util.*;
public class Ejercicio2{
 public static void run(){
  Scanner sc=new Scanner(System.in);
  LocalDate n=LocalDate.parse(sc.next());
  System.out.println(LocalDate.now().toEpochDay()-n.toEpochDay());
 }}