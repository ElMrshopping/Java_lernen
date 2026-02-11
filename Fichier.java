
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
public class Fichier {
    public static void main(String[] args) throws Exception{
        Path chemin = Paths.get("fichier.txt");// recuperation du chemin du fichier
        BufferedReader buffer;
        try {
            buffer = Files.newBufferedReader(chemin);// lecture du fichier
            buffer.skip(5);//ici on precise que la lecture va commencer a partir du 5 caractere de la premiere ligne
            String line;
            while((line=buffer.readLine()) != null)
            {
                System.out.println(line);// lecture ligne par ligne
            }
        } catch (IOException e) {
            System.out.println("IOException :" + e.getMessage());
        }
        catch(Exception ex)
        {
            System.out.println("Exception :" + ex.getMessage());
        }
       /*  System.out.println("Systeme Enregistrement");
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Nom :");
        String name = bf.readLine();
        System.out.println("Prenom :");
        String prenom = bf.readLine();
        System.out.println("E-Mail :");
        String mail = bf.readLine();
        Scanner sc = new Scanner(System.in);
        System.out.println("Matricule :");
        int matricule= sc.nextInt();
        sc.close();
        Path pfad = Paths.get("anmelden.txt");
        StandardOpenOption mode = StandardOpenOption.CREATE.APPEND;
        Charset charset = Charset.forName("UTF-8");
        //StandardOpenOption est une enumeration et avec CREATE on cree le fichier s'il n'existe pas et avec APPEND on peut ecrire de nouveau sans ecraser les donnees anciennes
        if(!name.isEmpty() && !prenom.isEmpty()  && !mail.isEmpty() )
        {
           try {
               BufferedWriter buffw = Files.newBufferedWriter(pfad, charset, mode);
               buffw.write(matricule + ":" +prenom + name + ":" + mail );
               buffw.newLine();
               buffw.close();
               System.out.println("Enregistrement reussi");
           } catch (IOException io) {
            System.out.println("IOException :" +io.getMessage());
           }
           catch(Exception exp){
               System.out.println("Exception :" +exp.getMessage());
           }
        }
        else{
            System.out.println("Enregistrement impossible");
        }
        BufferedReader lec;
        try {
            lec = Files.newBufferedReader(pfad);
            String zeile;
            while((zeile=lec.readLine()) != null)
            {
                System.out.println(zeile);
            }
        } catch (IOException exp) {
            System.out.println(exp.getMessage());
        }
        catch(Exception e){
           System.out.println(e.getMessage());
        }*/
        Path chem = Paths.get("fichier.txt");
        if(Files.exists(chem))
        {
            System.out.println("fichier existe");
        }
        else{
            System.out.println("fichier introuvable");
        }
        Path sr = Paths.get("Dossier");
        try {
            Files.createDirectory(sr);
        }
        catch(IOException ec)
        {
            System.out.println(ec.getMessage());
        } 
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
        if(Files.isDirectory(sr))// verifie si c' est un dossier
        {
            System.out.println("c est un Dossier");
        }
        else if(Files.isRegularFile(sr))// verifie si c' est un fichier
        {
            System.out.println("c est un fichier");
        }
        else{
            System.out.println("c est introuvable");
        }
        Path filesource = Paths.get("essai.txt");
        Path filedestination = sr.resolve(chem);
        try
        {
        Files.move(filesource , filedestination);// on prend tout ce qui est dans le fichier source pour le place dans le fichier destination et on supprime le fichier source par la suite

        }
        catch (IOException error)
        {
            System.out.println(error.getMessage());
        }
        try {
            System.err.println(Files.size(filedestination));
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
