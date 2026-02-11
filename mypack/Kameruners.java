package mypack;

public abstract  class Kameruners {
    protected String nationalite;
    protected boolean result;
    public void Nationalite(String nation)
    {
        this.nationalite = nation;
        if(this.nationalite.equals("camerounaise") == true)
        {
            System.out.println("vous etes Camerounais");
            result = true;
        }
        else
        {
            System.out.println("Vous n' etes pas Camerounais");
            result = false;
        }
    }
    public abstract void vote();
    public abstract  void pass();
    
}
// les classes abstracts sont utilises pour factoriser du code 
// lorsque deux classes implemtent les memes methodes alors on peut creer une classe abstract qui va contenir ces methodes
// une classe est abstract lorqu'elle implemente au moins une methode abstract