package mypack;
public class Teacher {
    protected  String nom;
    String matrikele;
    public void Anmeldung(String name) 
    { 
      this.nom = name;
      if(this.nom.length() == 0)
      {
         System.out.println("Anmeldung nicht möglich");
      }
      else{
        System.out.println("Erfolg : " + this.nom );
      }
    }
    public void Gehalt(String matrikel)
    {
        this.matrikele = matrikel;
        if(this.matrikele.length() == 8)
        {
            System.out.println(this.matrikele + " " + "richtig und ist das Gehalt schon da");
        }
        else{
            System.out.println(this.matrikele + " " +"falsch");
        }
    }
}
