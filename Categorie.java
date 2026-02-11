public enum Categorie {
    MEUBLE(25000),
    STUDIO(2500),
    CHAMBRE(1500);
    private int prix;
    private Categorie(int prix) {
        this.prix = prix;
    }
    public int getprix()
    {
        return prix;
    }
    
}
