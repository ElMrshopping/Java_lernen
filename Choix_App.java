public class Choix_App {
    public int choix(String choix)
    {
        int prix;
        Categorie cat;
      if(choix.equals("1"))
      {
        cat = Categorie.MEUBLE;
        prix = cat.getprix();
        return prix;
        
      }
      else if(choix.equals("2"))
      {
         cat= Categorie.STUDIO;
         prix = cat.getprix();
         return prix;
      }
      else
      {
        cat = Categorie.CHAMBRE;
        prix = cat.getprix();
        return prix;
      }
    }
}
