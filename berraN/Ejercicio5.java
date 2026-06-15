package resol.berraN;
import java.time.*;
public class Ejercicio5{
 public static void run(){
  LocalDateTime p=LocalDateTime.of(2026,6,25,19,20);
  long d=Duration.between(LocalDateTime.now(),p).toDays();
  System.out.println(d+" dias");
 }}