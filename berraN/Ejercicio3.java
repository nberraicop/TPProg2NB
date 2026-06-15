package resol.berraN;
import java.time.*;
public class Ejercicio3{
 public static void run(){
  System.out.println(Duration.between(LocalTime.of(7,0),LocalTime.of(15,0)).toMinutes());
 }}