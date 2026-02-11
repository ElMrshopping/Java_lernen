
import java.time.DayOfWeek;
import java.time.LocalDate;
public class Gestion {
    public static void main(String[] args) {
       DayOfWeek jourActuel = LocalDate.now().getDayOfWeek();
       Jour monjour = traduction_fr(jourActuel);
       if(monjour.ouvrable())
       {
        System.out.println(monjour+ "  " +"est un jour ouvrable");
       }
       else{
        System.out.println(monjour+"est un weekend");
       }
    }
    public static Jour traduction_fr(DayOfWeek day)
    {
        switch (day) {
          case MONDAY : return Jour.LUNDI;
          case TUESDAY : return Jour.MARDI;
          case WEDNESDAY : return Jour.MERCREDI;
          case THURSDAY : return Jour.JEUDI;
          case FRIDAY : return Jour.VENDREDI;
          case SATURDAY : return Jour.SAMEDI;
          case SUNDAY : return Jour.DIMANCHE;
          default: throw new IllegalArgumentException();
        }
    }
}
