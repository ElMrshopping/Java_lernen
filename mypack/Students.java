package mypack;
public final class Students  extends Teacher { 
    private int ag ;
    public void Age (int age , String name )
    {
     this.ag = age;
       if(this.ag < 15)
       {
        System.out.println("Leider noch jung");
       }
       else{
        //this.name=nom;
        super.Anmeldung(name); // super est utilise pour pouvoir acceder a la classe superieure
       }
    }
}
