public class Registration{
    private static int number_reg = 5; // variable de classe
    private int dexpiration;
    public Registration(int expiration)
    {
        if (number_reg > 0) {
            this.dexpiration = expiration;
            number_reg --;
            System.out.println("Logiciel valide (expiration :"+this.dexpiration+")");
            System.out.println("Enregistrement restant :" +number_reg);
            
        } else {
            System.out.println("Enregistrement epuise");
        }
      /*this.dexpiration = expiration;
      System.out.println("Le produit est valide jusqu' a :" +this.dexpiration);*/
    }
    public int getexpiration()//getteur: pour la lecture de la donnee
    {
        return this.dexpiration;
    }
    public void setexpiration(int expiration) // setteur: permet d'acceder a une donne depuis l'exterieur
    {
        this.dexpiration = expiration;
    }
    public static int getnumberreg ()
    {
        return number_reg;
    }
}