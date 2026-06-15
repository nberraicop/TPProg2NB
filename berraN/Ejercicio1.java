package resol.berraN;
import java.time.*;import java.util.*;
public class Ejercicio1{
 public static void run(){
  Scanner sc=new Scanner(System.in);
  LocalDateTime a=LocalDateTime.parse(sc.next());
  LocalDateTime b=LocalDateTime.parse(sc.next());
  System.out.println(a.isAfter(b)?"Mayor 1":"Mayor 2");
 }}