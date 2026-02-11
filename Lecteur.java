import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Lecteur{
    public static void main(String[] args) throws Exception {
        BufferedReader bfr = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Nom:");
        String name = bfr.readLine();
        Genericite <String>genericte = new Genericite<String>();
        genericte.affichage(name);
    }
}
