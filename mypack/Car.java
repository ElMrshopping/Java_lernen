package mypack;
import java.util.Scanner;
public class Car extends Vehicules implements Carsable{//une classe peut implementer plusieurs interfaces mais peut extends q'une seule classe abstract
    public void mercedes()
    {
        System.out.println("Vitesse : \n");
        super.vitesse(20);
    }
    public void essence()
    {
        System.out.println("Gasoil");
    }
    public void prix()
    {
        Scanner pr = new Scanner(System.in);
        System.out.println("Donnez le prix de la voiture");
        int prix = pr.nextInt();
        System.out.println("le prix de cette voiture est :" +prix);
        pr.close();
    }
}
