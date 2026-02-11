
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
public class Hotel { 
    public static void main(String[] args) throws Exception { 
        String choix = null;
        BufferedReader bf = null;
        try{
         bf = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Bienvenue chez Taketapiol");
        System.out.println("Veillez choisir une Option");
        System.out.println("1.S' Enregistrer");
        System.out.println("2.Se Connecter");
        System.out.println("Enterz votre choix:");
        choix = bf.readLine();
        }
        catch(IOException e)
        {
            System.out.println(e.getMessage());
        }
        String name ;
        String prenom;
        String cni;
        String mail;
        String passwort;
        String  file ="hotel.txt";
        if(choix.equals("1"))
        {
        System.out.println("Bienvenue sur le Systeme d' Enregistrement");
        System.out.println("Nom :");
        name = bf.readLine();
        System.out.println("Prenom :");
        prenom = bf.readLine();
        System.out.println("E-Mail :");
        mail = bf.readLine();
        System.out.println("Numero CNI :");
        cni= bf.readLine();
        System.out.println("Passwort :");
        passwort= bf.readLine();
        Path fichier = Paths.get(file);
        StandardOpenOption mode = StandardOpenOption.CREATE;
        Charset charset = Charset.forName("UTF-8");
        boolean result = verification(file , cni);
        if(!name.isEmpty() && !prenom.isEmpty() && !mail.isEmpty() && !cni.isEmpty() && !passwort.isEmpty())
        {
            if(result == false)
            {
        try{
        
        BufferedWriter bfw = Files.newBufferedWriter(fichier,charset,mode,StandardOpenOption.APPEND);
        bfw.write(cni + ":" +prenom + name + ":" + mail + ":" + passwort);
        bfw.newLine();
        bfw.close();
        }
        catch(IOException exc)
        {
            System.out.println(exc.getMessage());
        }
    }
    else
    {
        System.out.println("Vous etes deja enregistres");
    }
    }
    }
    else
    {
        System.out.println("Connection");
        System.out.println(" Numero CNI :");
        String cni2 = bf.readLine();
        System.out.println("Name :");
        String name2 = bf.readLine();
        boolean reponse = verification(file, cni2);
        int prix = 0;
        String sejour;
        if(reponse == true)
        {
            System.out.println("Heureux de vous revoir"+name2);
            System.out.println("Veillez choisir une Categorie :");
            System.out.println("1.Appartement Meuble");
            System.out.println("2.Studio");
            System.out.println("3.Chambre");
            String choix_cat = bf.readLine();
            Choix_App choix_app = new Choix_App();
            prix = choix_app.choix(choix_cat);
            System.out.println("Prix :" + prix + "/Jour");
            System.out.println("Donnez la Duree du Sejour(en Jour) :");
            sejour = bf.readLine();
            LocalDate date_debut = LocalDate.now();
            int sejour_in_int = Integer.parseInt(sejour);
            LocalDate date_fin = date_debut.plusDays(sejour_in_int);
            System.out.println("Vous avez reserver du:" + date_debut  +"au:" + " " + date_fin);
            int montant = prix * sejour_in_int;
            System.out.println("Montant Total :" + montant);
        }
        else{
            System.out.println("Compte introuvable!");
        }
    }
        bf.close();
      
    }
    public static boolean verification(String name_file , String cni_num )
    {
       Path file = Paths.get(name_file);
       String line;
       try{
       BufferedReader bfr = Files.newBufferedReader(file);
       while((line=bfr.readLine())!= null)
       {
          if(line.startsWith(cni_num +":"))
          {
            bfr.close();
            return true;
          }

       }
       bfr.close();
       }
       catch(IOException e){
            System.out.println(e.getMessage());
            return false;
       }
       catch(Exception ex)
       {
         System.out.println(ex.getMessage());
         return false;
       }
       return false;
    }
}

