package resol.berraN;
import java.time.*;import java.util.*;
public class Ejercicio6{
 public static void run(){
  Scanner sc=new Scanner(System.in);
  LocalDate n=LocalDate.parse(sc.next());
  LocalDate h=LocalDate.now();
  LocalDate p=n.withYear(h.getYear());
  if(p.isBefore(h))p=p.plusYears(1);
  System.out.println(p.toEpochDay()-h.toEpochDay());
 }}