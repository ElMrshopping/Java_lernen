
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.io.IOException;
import java.io.InputStreamReader;

public class Enregistrement { 
    public static void main(String[] args) throws Exception { 
        System.out.println("Systeme Enregistrement");
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Nom :");
        String name = bf.readLine();
        System.out.println("Prenom :");
        String prenom = bf.readLine();
        System.out.println("E-Mail :");
        String mail = bf.readLine();
        System.out.println("Matricule :");
        String matricule= bf.readLine();
        bf.close();
        String file ="enregistrement.txt";
        Path fichier = Paths.get(file);
        StandardOpenOption mode = StandardOpenOption.CREATE;
        Charset charset = Charset.forName("UTF-8");
        boolean result = verification(file , matricule);
        if(!name.isEmpty() && !prenom.isEmpty() && !mail.isEmpty() && !matricule.isEmpty())
        {
            if(result == false)
            {
        try{
        
        BufferedWriter bfw = Files.newBufferedWriter(fichier,charset,mode,StandardOpenOption.APPEND);
        bfw.write(matricule + ":" +prenom + name + ":" + mail );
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
        System.out.println("Sie sind schon angemeldet");
    }
    }
    }
    public static boolean verification(String name_file , String matricule )
    {
       Path file = Paths.get(name_file);
       String line;
       try{
       BufferedReader bfr = Files.newBufferedReader(file);
       while((line=bfr.readLine())!= null)
       {
          if(line.startsWith(matricule +":"))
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
