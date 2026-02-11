package mypack;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ListIterator;
import java.util.Scanner;
public class Etudiantant {
    public void inscription() throws Exception
    {
        ArrayList<String> anmeldung = new ArrayList<String>(10000);
        System.out.println("System Enregistrement ");
        System.out.println("Veillez saisir votre Nom");
        BufferedReader sc = new BufferedReader(new InputStreamReader(System.in));
        String name = sc.readLine();
        anmeldung.add(name);
        for(String angemeldet : anmeldung)
        {
            System.out.println(angemeldet);
        }
        ArrayList<Integer> number = new ArrayList<Integer>(10);
        for (int i = 0; i < 10; i++) {
           Scanner scan = new Scanner(System.in);
           System.out.println("Veillez saisir un nombre");
           int nbre = scan.nextInt();
           number.add(nbre); 
           scan.close();
        }
        number.remove(9);
        System.out.println("\n");
        Collections.sort(number);
        ListIterator<Integer> lit = number.listIterator();
        while(lit.hasNext())
        {
           System.out.println( lit.next());
        }
        
    }
}
